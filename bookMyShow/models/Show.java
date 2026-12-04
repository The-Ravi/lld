package lld.bookMyShow.models;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public class Show {
    private final String id;
    private final Movie movie;
    private final LocalDateTime startTime;
    private final HashMap<String , ShowSeat> seats = new LinkedHashMap<>();
    private final ReentrantLock lock = new ReentrantLock();


    public Show(String id, Movie movie, LocalDateTime startTime, List<ShowSeat> showSeatList) {
        this.id = id;
        this.movie = movie;
        this.startTime = startTime;
        for(ShowSeat s : showSeatList) seats.put(s.getSeatId(),s);
    }

    //lock seat all or nothing

    public boolean lockSeats(List<String> seatIds, String userId, Duration holdFor){
        lock.lock();
        try{
            Instant now = Instant.now();
            for(String s : seatIds){
                ShowSeat showSeat = getSeat(s);   //check all seats availability
                if(!showSeat.isAvailable(now)) return  false;
            }
            Instant expiry = now.plus(holdFor);
            for(String s : seatIds){
                seats.get(s).lock(userId, expiry);
            }
            return true;
        }finally {
            lock.unlock();
        }
    }

    public boolean isHeldBy(List<String> seatIds, String userId){
        lock.lock();
        try {
            Instant now = Instant.now();
            for(String s : seatIds){
                ShowSeat showSeat = getSeat(s);
                if(!showSeat.isHeldBy(userId, now)) return false;
            }
            return true;
        }finally{
            lock.unlock();
        }
    }

    //BOOK SEAT AFTER LOCK if user still holds the lock
    public boolean confirmSeats(List<String> seatIds, String userId){
        lock.lock();
        try {
            Instant now = Instant.now();
            for(String s : seatIds){
                ShowSeat showSeat = getSeat(s);
                if(!showSeat.isHeldBy(userId, now)) return false;
            }

            for(String s : seatIds){
                seats.get(s).book();
            }
            return  true;
        }finally {
            lock.unlock();
        }
    }

    public void releaseSeats(List<String> seatIds, String userId){
        lock.lock();
        try {
            Instant now = Instant.now();
            for(String s : seatIds){
                ShowSeat showSeat = getSeat(s);
                if(showSeat.isHeldBy(userId, now)) showSeat.release();
            }
        }finally {
            lock.unlock();
        }
    }

    public int priceOf(List<String> seatIds){
        int total = 0;
        for(String s : seatIds) total+=seats.get(s).getPrice();
        return total;
    }

    public ShowSeat getSeat(String seatId){
        ShowSeat seat = seats.get(seatId);
        if(seat == null) throw  new IllegalStateException("now Seat Found for this seatId : "+ seatId);
        return  seat;
    }
}
