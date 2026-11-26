package lld.parkingLot;

import lld.parkingLot.dtos.Ticket;
import lld.parkingLot.dtos.Vehicle;
import lld.parkingLot.enums.SpotType;
import lld.parkingLot.exceptions.ParkingException;
import lld.parkingLot.strategies.PricingStrategy;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ParkingLot {
    private final PricingStrategy strategy;
    private final List<ParkingFloor> parkingFloor;
    private final Map<String, Ticket> activeTickets = new ConcurrentHashMap<>();
    private final AtomicInteger ticketCounter = new AtomicInteger(0);

    public ParkingLot(List<ParkingFloor> parkingFloor, PricingStrategy strategy){
        this. parkingFloor = parkingFloor;
        this.strategy = strategy;
    }

    public Ticket park(Vehicle vehicle){
       SpotType needed = vehicle.getType().getSpotType();
       for(ParkingFloor floor : parkingFloor){
          Optional<ParkingSpot> parkingSpot = floor.allocate(needed);
          if(parkingSpot.isPresent()){
              Ticket ticket = new Ticket("T" + ticketCounter, vehicle, parkingSpot.get(), LocalDateTime.now());
              activeTickets.put(ticket.getId(), ticket);
              return ticket;
          }
       }

       throw new ParkingException("No" + needed + "spot available for this vehicle");

    }

    public double unPark(String ticketId, LocalDateTime exitTime){
        Ticket ticket = activeTickets.remove(ticketId);
        if(ticket == null) throw new IllegalStateException("Invalid ticket : "+ ticketId);
        ticket.getSpot().release();
        return strategy.calculate(ticket, exitTime);
    }
}
