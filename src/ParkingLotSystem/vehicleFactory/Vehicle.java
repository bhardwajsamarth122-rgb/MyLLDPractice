package ParkingLotSystem.vehicleFactory;

import ParkingLotSystem.SpotVehicleType.SpotType;
import ParkingLotSystem.SpotVehicleType.VehicleType;

public abstract class Vehicle {
    private Long regId;

    public Vehicle (Long regId) {
        this.regId = regId;
    }
    public  Long getRegId() {
        return regId;
    }
    public abstract VehicleType getVehicleType();
    public abstract SpotType getSpotType();
}
