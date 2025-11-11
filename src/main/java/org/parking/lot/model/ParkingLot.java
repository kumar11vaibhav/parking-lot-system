package org.parking.lot.model;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
public class ParkingLot {

    private final String id = UUID.randomUUID().toString();
    private final Map<String, ParkingFloor> parkingFloorMap;

    public ParkingLot() {
        this.parkingFloorMap = new HashMap<>();
    }

    public void addParkingFloor(String id, ParkingFloor parkingFloor) {
        parkingFloorMap.put(id, parkingFloor);
    }

    public void removeParkingFloor(String id) {
        parkingFloorMap.remove(id);
    }
}
