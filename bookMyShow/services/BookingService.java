package lld.bookMyShow.services;

import lld.bookMyShow.enums.BookingStatus;
import lld.bookMyShow.models.Booking;
import lld.bookMyShow.models.Show;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class BookingService {

    private final Duration holdDuration;
    private final PaymentService paymentService;
    private final Map<String, Booking> bookings = new ConcurrentHashMap<>();
    private final AtomicInteger counter = new AtomicInteger();

    public BookingService(Duration holdDuration, PaymentService paymentService) {
        this.holdDuration = holdDuration;
        this.paymentService = paymentService;
    }

    //step 1 hold seats
    public Booking initiateBooking(String userId, Show show, List<String> seatIds){
        if(seatIds.isEmpty()) throw new IllegalArgumentException("Select at least a seat");
        if(!show.lockSeats(seatIds, userId, holdDuration)){
            throw new IllegalStateException("Seats not available");
        }
        Booking booking = new Booking("B" + counter.incrementAndGet() , userId, show, seatIds, show.priceOf(seatIds));
        bookings.put(booking.getId(), booking);
        return  booking;
    }

    // step 2 pay and confirm
    public void confirmAndPay(String bookingId){
        Booking b = bookings.get(bookingId);
        if(b == null){
            throw new IllegalArgumentException("Unknown booking : " + bookingId);
        }
        synchronized (b){
            Show show = b.getShow();

            if(!show.isHeldBy(b.getSeatIds(), b.getUserId())){
                b.setBookingStatus(BookingStatus.EXPIRED);
                throw new IllegalStateException("Hold expired, please selects the seats again : " + bookingId);
            }

            if(!paymentService.pay(b.getUserId(), b.getAmount())){
                show.releaseSeats(b.getSeatIds(), b.getUserId());
                b.setBookingStatus(BookingStatus.FAILED);
                throw new IllegalStateException("Payment failed for bookingId : " + bookingId);
            }

            if(!show.confirmSeats(b.getSeatIds(), b.getUserId())){
                paymentService.refund(b.getUserId(), b.getAmount());
                b.setBookingStatus(BookingStatus.FAILED);
                throw new IllegalStateException("Hold expired during payment , refunded amount " + b.getAmount());

            }
            b.setBookingStatus(BookingStatus.CONFIRMED);
        }
    }

    //before paying user abonded
    public void cancel(String bookingId){
        Booking b = bookings.get(bookingId);
        if(b == null){
            throw new IllegalArgumentException("Unknown booking : " + bookingId);
        }
        synchronized (b){
            if(b.getBookingStatus() == BookingStatus.PENDING){
                b.getShow().releaseSeats(b.getSeatIds(), b.getUserId());
                b.setBookingStatus(BookingStatus.EXPIRED);
            }

        }

    }


}
