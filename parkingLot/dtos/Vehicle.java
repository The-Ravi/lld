package lld.parkingLot.dtos;

import lld.parkingLot.enums.VehicleType;

public class Vehicle {
    private final VehicleType type;
    private final String number;

    public Vehicle(String number, VehicleType vehicleType){
        this.number = number;
        this.type = vehicleType;
    }

    public VehicleType getType() {return this.type;}
    public String getNumber(){return this.number;}

}
