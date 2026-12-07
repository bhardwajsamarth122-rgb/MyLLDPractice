package ParkingLotSystem.vehicleFactory.vehicles;

import ParkingLotSystem.SpotVehicleType.SpotType;
import ParkingLotSystem.SpotVehicleType.VehicleType;
import ParkingLotSystem.vehicleFactory.Vehicle;

public class Car extends Vehicle {

    public Car(Long regId) {
        super(regId);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.CAR;
    }

    @Override
    public SpotType getSpotType() {
        return SpotType.MEDIUM;
    }
}
