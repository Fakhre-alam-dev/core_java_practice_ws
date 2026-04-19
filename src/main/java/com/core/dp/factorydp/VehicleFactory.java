package com.core.dp.factorydp;

public class VehicleFactory {
    public  static Vehicle getVehicle(String type){
        if(type==null){
            return null;
        }
        else if(type.equalsIgnoreCase("CAR")){
            return new Car();
        }
        else if(type.equalsIgnoreCase("BIKE")){
            return new Bike();
        }
        throw new IllegalArgumentException("unknown vehicle type");
    }
}
