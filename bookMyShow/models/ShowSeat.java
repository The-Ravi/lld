package lld.bookMyShow.models;

import lld.bookMyShow.enums.SeatStatus;

import java.time.Instant;

public class ShowSeat {
    private final String seatId;
    private final int price;
    private SeatStatus status = SeatStatus.AVAILABLE;
    private String lockedBy;
    private Instant lockExpiry;

    public ShowSeat(String seatId, int price){
        this.seatId = seatId;
        this.price = price;
    }

    public boolean isAvailable(Instant now){
        return status == SeatStatus.AVAILABLE
                || (status == SeatStatus.LOCKED && now.isAfter(lockExpiry));
    }

    public boolean isHeldBy(String userId, Instant now){
        return status == SeatStatus.LOCKED
                &&  userId.equalsIgnoreCase(lockedBy)
                && !now.isAfter(lockExpiry);
    }

    public void lock(String userId, Instant lockExpiry){
        status = SeatStatus.LOCKED;
        this.lockedBy = userId;
        this.lockExpiry = lockExpiry;
    }

    public void book(){
        status = SeatStatus.BOOKED;
        lockedBy = null;
        lockExpiry = null;
    }

    public void release(){
        status = SeatStatus.AVAILABLE;
        lockedBy = null;
        lockExpiry = null;
    }

    public String getSeatId (){return this.seatId;}
    public int getPrice() {return this.price;}
}
