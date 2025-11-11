package org.parking.lot.model;

import org.parking.lot.enums.VehicleType;

public class Car extends Vehicle {

    public Car(String number) {
        super(VehicleType.CAR, number);
    }
}
