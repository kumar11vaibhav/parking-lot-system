package org.parking.lot.service;

import lombok.extern.slf4j.Slf4j;
import org.parking.lot.enums.VehicleType;
import org.parking.lot.model.Bike;
import org.parking.lot.model.Car;
import org.parking.lot.model.Vehicle;

@Slf4j
public class VehicleFactory {

    public static Vehicle getInstance(VehicleType vehicleType, String vehicleNumber) {

        log.info("Returning vehicle object for type: {}", vehicleType);
        return switch (vehicleType) {
            case CAR -> new Car(vehicleNumber);
            case BIKE -> new Bike(vehicleNumber);
        };
    }
}
