package org.parking.lot.repository;

import org.parking.lot.enums.VehicleType;

public class ParkingFareRepository {

    public double getBaseFare(VehicleType type) {
        return switch (type) {
            case CAR -> 20.0;
            case BIKE -> 5.0;
        };
    }

    public double getFarePerHour(VehicleType type) {
        return switch (type) {
            case CAR -> 30.0;
            case BIKE -> 10.0;
        };
    }

    public double getFixedFare(VehicleType type) {
        return switch (type) {
            case CAR -> 50.0;
            case BIKE -> 20.0;
        };
    }
}
