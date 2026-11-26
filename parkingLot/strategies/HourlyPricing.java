package lld.parkingLot.strategies;

import lld.parkingLot.dtos.Ticket;
import lld.parkingLot.enums.VehicleType;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;

public class HourlyPricing implements PricingStrategy {

    private final  Map<VehicleType, Double> ratePerHour = Map.of(
            VehicleType.BIKE , 20.0,
            VehicleType.CAR , 50.0,
            VehicleType.TRUCK , 100.0
    );

    @Override
    public double calculate(Ticket ticket, LocalDateTime exitTime) {
        long minutes = Duration.between(ticket.getEntryTime(), exitTime).toMinutes();
        long hours = Math.max(1, (minutes + 59)/60); //round up, minimum 1 hour
        return hours * ratePerHour.get(ticket.getVehicle().getType());
    }
}
