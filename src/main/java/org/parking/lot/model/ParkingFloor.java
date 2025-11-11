package org.parking.lot.model;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
public class ParkingFloor {

    private final String id = UUID.randomUUID().toString();
    private final Map<String, ParkingSpot> parkingSpotMap;

    public ParkingFloor() {
        this.parkingSpotMap = new HashMap<>();
    }

    public void addParkingSpot(String id, ParkingSpot parkingSpot) {
        parkingSpotMap.put(id, parkingSpot);
    }

    public void removeParkingSpot(String id) {
        parkingSpotMap.remove(id);
    }
}
