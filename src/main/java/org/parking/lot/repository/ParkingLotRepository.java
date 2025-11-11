package org.parking.lot.repository;

import org.parking.lot.enums.VehicleType;
import org.parking.lot.model.ParkingFloor;
import org.parking.lot.model.ParkingLot;
import org.parking.lot.model.ParkingSpot;

import java.util.HashMap;
import java.util.Map;

public class ParkingLotRepository {

    private static final Map<String, ParkingLot> parkingLotMap = new HashMap<>();

    public void addParkingLot(String id, ParkingLot parkingLot) {
        parkingLotMap.put(id, parkingLot);
    }

    public ParkingLot getParkingLot(String parkingLotId) {
        return parkingLotMap.get(parkingLotId);
    }

    public ParkingSpot getFirstUnOccupiedParkingSpot(ParkingLot parkingLot,
                                                     VehicleType vehicleType) {
        ParkingSpot parkingSpot = null;

        for (Map.Entry<String, ParkingFloor> parkingFloor :
                parkingLot.getParkingFloorMap().entrySet()) {
            for (Map.Entry<String, ParkingSpot> parkingSpots:
                    parkingFloor.getValue().getParkingSpotMap().entrySet()) {
                ParkingSpot currentSpot = parkingSpots.getValue();
                if (!currentSpot.getIsOccupied().get() &&
                        currentSpot.getVehicleType().equals(vehicleType)) {
                    parkingSpot = currentSpot;
                    break;
                }
            }
        }

        return parkingSpot;
    }

    public ParkingSpot getParkingSpotById(ParkingLot parkingLot, String parkingSpotId) {
        ParkingSpot parkingSpot = null;

        for (Map.Entry<String, ParkingFloor> parkingFloor :
                parkingLot.getParkingFloorMap().entrySet()) {
            for (Map.Entry<String, ParkingSpot> parkingSpots:
                    parkingFloor.getValue().getParkingSpotMap().entrySet()) {
                ParkingSpot currentSpot = parkingSpots.getValue();
                if (currentSpot.getId().equals(parkingSpotId)) {
                    parkingSpot = currentSpot;
                    break;
                }
            }
        }

        return parkingSpot;
    }
}
