package lld.parkingLot.enums;

public enum VehicleType {
    BIKE(SpotType.SMALL), CAR(SpotType.MEDIUM), TRUCK(SpotType.LARGE);
    private  final SpotType spotType;

     VehicleType(SpotType type) {
        this.spotType = type;
    }

    public SpotType getSpotType(){return this.spotType;}
}
