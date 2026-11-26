package lld.parkingLot;

import lld.parkingLot.enums.SpotType;

import java.util.concurrent.atomic.AtomicBoolean;

public class ParkingSpot {
    String id;
    SpotType spotType;
    private final AtomicBoolean free = new AtomicBoolean(true);

    public ParkingSpot(String id, SpotType type){
        this.id = id;
        this.spotType = type;
    }

    public boolean tryOccupy() {return free.compareAndSet(true, false);}
    public void release() {free.set(true);}
    public String getId () {return this.id;}
    public SpotType getSpotType() {return this.spotType;}
}

