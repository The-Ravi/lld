package lld.parkingLot;

import lld.parkingLot.dtos.Ticket;
import lld.parkingLot.dtos.Vehicle;
import lld.parkingLot.enums.SpotType;
import lld.parkingLot.enums.VehicleType;
import lld.parkingLot.strategies.HourlyPricing;

import java.util.List;

public class ParkingMain {
    public static void main(String[] args) {
        List<ParkingFloor> floors = List.of(
                new ParkingFloor(1, List.of(
                        new ParkingSpot("F1-S1", SpotType.SMALL),
                        new ParkingSpot("F1-M1", SpotType.MEDIUM))),
                new ParkingFloor(2, List.of(
                        new ParkingSpot("F2-M1", SpotType.MEDIUM),
                        new ParkingSpot("F2-L1", SpotType.LARGE)))
        );

        ParkingLot lot = new ParkingLot(floors, new HourlyPricing());

        Ticket t1 = lot.park(new Vehicle("HR26AB1234", VehicleType.CAR));
        System.out.println("Parked at " + t1.getSpot().getId());   // F1-M1

        Ticket t2 = lot.park(new Vehicle("DL3CX5678", VehicleType.CAR));
        System.out.println("Parked at " + t2.getSpot().getId());   // F2-M1

        double fee = lot.unPark(t1.getId(), t1.getEntryTime().plusMinutes(150));
        System.out.println("Fee: ₹" + fee);
    }
}
