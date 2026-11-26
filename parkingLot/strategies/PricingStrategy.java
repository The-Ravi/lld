package lld.parkingLot.strategies;

import lld.parkingLot.dtos.Ticket;

import java.time.LocalDateTime;

public interface PricingStrategy {
    double calculate(Ticket ticket, LocalDateTime exitTime);
}
