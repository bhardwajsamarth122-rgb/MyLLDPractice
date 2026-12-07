package ParkingLotSystem.vehicleFactory.vehicles;

import ParkingLotSystem.SpotVehicleType.SpotType;
import ParkingLotSystem.SpotVehicleType.VehicleType;
import ParkingLotSystem.vehicleFactory.Vehicle;

public class Truck extends Vehicle {
    public Truck(Long regId) {
        super(regId);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.TRUCK;
    }

    @Override
    public SpotType getSpotType() {
        return SpotType.LARGE;
    }
}
