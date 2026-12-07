package ParkingLotSystem.vehicleFactory;

import ParkingLotSystem.vehicleFactory.vehicles.Bike;
import ParkingLotSystem.vehicleFactory.vehicles.Car;
import ParkingLotSystem.vehicleFactory.vehicles.Truck;

import java.util.Locale;

public class VehicleFactory {
    private Long regId = 1L;

    public Vehicle getVehicle(String vehicle) {
        vehicle = vehicle.toLowerCase(Locale.ROOT).trim();

        if(vehicle.equals("car")) {
            return new Car(regId++);
        }else if(vehicle.equals("bike")) {
            return new Bike(regId++);
        } else if(vehicle.equals("truck")) {
            return new Truck(regId);
        }

        throw new IllegalArgumentException("Vehicle type is not allowed");
    }

}
