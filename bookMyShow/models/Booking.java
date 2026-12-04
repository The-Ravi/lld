package lld.bookMyShow.models;

import lld.bookMyShow.enums.BookingStatus;

import java.util.List;

public class Booking {

    private final String id;
    private final String userId;
    private final Show show;
    private final List<String> seatIds;
    private final int amount;
    private volatile BookingStatus bookingStatus = BookingStatus.PENDING;


    public Booking(String id, String userId, Show show, List<String> seatIds, int amount) {
        this.id = id;
        this.userId = userId;
        this.show = show;
        this.seatIds = List.copyOf(seatIds);
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public Show getShow() {
        return show;
    }

    public List<String> getSeatIds() {
        return seatIds;
    }

    public int getAmount() {
        return amount;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }


}
