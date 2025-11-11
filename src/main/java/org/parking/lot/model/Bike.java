package org.parking.lot.model;

import org.parking.lot.enums.VehicleType;

public class Bike extends Vehicle {

    public Bike(String number) {
        super(VehicleType.BIKE, number);
    }
}
