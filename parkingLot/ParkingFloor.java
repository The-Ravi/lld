package lld.parkingLot;

import lld.parkingLot.enums.SpotType;

import java.util.List;
import java.util.Optional;

public class ParkingFloor {
    private int number;
    private List<ParkingSpot> spots;

    public ParkingFloor(int number, List<ParkingSpot> spots){
        this.number = number;
        this.spots = spots;
    }

    public Optional<ParkingSpot> allocate(SpotType type){
        for(ParkingSpot spot : spots){
           if(spot.getSpotType() == type && spot.tryOccupy()){
                return Optional.of(spot);
           }
        }
        return Optional.empty();
    }
}
