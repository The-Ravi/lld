package lld.bookMyShow;

import lld.bookMyShow.models.Booking;
import lld.bookMyShow.models.Movie;
import lld.bookMyShow.models.Show;
import lld.bookMyShow.models.ShowSeat;
import lld.bookMyShow.services.BookingService;
import lld.bookMyShow.services.FakePaymentService;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingMain {
    public static void main(String[] args) throws Exception {
        List<ShowSeat> seats = new ArrayList<>();
        for (String id : List.of("A1", "A2", "A3", "A4", "A5")) seats.add(new ShowSeat(id, 200));

        Show show = new Show("S1", new Movie("M1", "Interstellar"),
                LocalDateTime.now().plusHours(3), seats);

        // short hold (300 ms) so the expiry demo is quick
        BookingService svc = new BookingService(Duration.ofMillis(300), new FakePaymentService());

        // 1. Overlapping seats: only one user can win, and the loser keeps nothing
        Booking b1 = svc.initiateBooking("ravi", show, List.of("A1", "A2"));
        System.out.println("ravi locked " + b1.getSeatIds());

        try {
            svc.initiateBooking("amit", show, List.of("A2", "A3"));   // A2 is taken
        } catch (IllegalStateException e) {
            System.out.println("amit: " + e.getMessage());
        }

        Booking b2 = svc.initiateBooking("amit", show, List.of("A3"));  // A3 is still free: all-or-nothing
        System.out.println("amit locked " + b2.getSeatIds());

        // 2. Ravi pays in time
        svc.confirmAndPay(b1.getId());
        System.out.println("ravi booking " + b1.getBookingStatus());

        // 3. Amit's hold expires, so neha can take A3
        Thread.sleep(400);
        Booking b3 = svc.initiateBooking("neha", show, List.of("A3"));
        System.out.println("neha locked " + b3.getSeatIds());

        try {
            svc.confirmAndPay(b2.getId());                            // amit is too late
        } catch (IllegalStateException e) {
            System.out.println("amit: " + e.getMessage());
        }
    }
}

