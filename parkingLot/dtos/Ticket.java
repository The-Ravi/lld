package lld.parkingLot.dtos;

import lld.parkingLot.ParkingSpot;

import java.time.LocalDateTime;

public class Ticket {
    private final String id;
    private final Vehicle vehicle;
    private final ParkingSpot spot;
    private final LocalDateTime entryTime;

    public Ticket(String id, Vehicle vehicle, ParkingSpot spot, LocalDateTime entryTime){
        this.id = id;
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = entryTime;
    }

    public String getId() {return this.id;}
    public Vehicle getVehicle() {return this.vehicle;}
    public ParkingSpot getSpot() {return this.spot;}
    public LocalDateTime getEntryTime(){return this.entryTime;}

}
