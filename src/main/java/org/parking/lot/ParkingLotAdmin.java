package org.parking.lot;

import lombok.Getter;
import org.parking.lot.enums.VehicleType;
import org.parking.lot.model.ParkingFloor;
import org.parking.lot.model.ParkingLot;
import org.parking.lot.model.ParkingSpot;
import org.parking.lot.repository.ParkingFareRepository;
import org.parking.lot.repository.ParkingLotRepository;
import org.parking.lot.service.ParkingFareManager;
import org.parking.lot.service.TimeBasedPricingStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public class ParkingLotAdmin {

    public static final Map<String, ParkingLot> parkingLots = new HashMap<>();
    public ParkingLotAdmin() {
        ParkingLotRepository parkingLotRepository = new ParkingLotRepository();
        ParkingLot parkingLot1 = new ParkingLot();
        ParkingLot parkingLot2 = new ParkingLot();
        ParkingLot parkingLot3 = new ParkingLot();

        ParkingFloor parkingFloor1 = new ParkingFloor();
        ParkingSpot parkingSpot = null;
        for (int i = 0; i < 16; i ++) {
            VehicleType vehicleType = VehicleType.CAR;
            if ((i % 4 == 0)) {
                vehicleType = VehicleType.BIKE;
            }

            parkingSpot = new ParkingSpot(vehicleType);
            parkingFloor1.addParkingSpot(parkingSpot.getId(), parkingSpot);
        }

        parkingLot1.addParkingFloor(parkingFloor1.getId(), parkingFloor1);
        parkingLotRepository.addParkingLot(parkingLot1.getId(), parkingLot1);
        parkingLotRepository.addParkingLot(parkingLot2.getId(), parkingLot2);
        parkingLotRepository.addParkingLot(parkingLot3.getId(), parkingLot3);

        parkingLots.put(parkingLot1.getId(), parkingLot1);
        parkingLots.put(parkingLot2.getId(), parkingLot2);
        parkingLots.put(parkingLot3.getId(), parkingLot3);

        ParkingFareManager.getInstance(
                new TimeBasedPricingStrategy(new ParkingFareRepository()));
    }

    public static void printParkingStructure(String parkingLotId) {
        ParkingLot parkingLot = parkingLots.get(parkingLotId);
        for (Map.Entry<String, ParkingFloor> parkingFloors:
                parkingLot.getParkingFloorMap().entrySet()) {
            for (Map.Entry<String, ParkingSpot> parkingSpot: parkingFloors.getValue().getParkingSpotMap().entrySet()) {
                System.out.print(parkingSpot.getKey().substring(0, 5));
                System.out.print(" | ");
            }
            System.out.println();
            for (Map.Entry<String, ParkingSpot> parkingSpot: parkingFloors.getValue().getParkingSpotMap().entrySet()) {
                System.out.print(parkingSpot.getValue().getVehicleType());
                System.out.print("  | ");
            }
            System.out.println();
            for (Map.Entry<String, ParkingSpot> parkingSpot: parkingFloors.getValue().getParkingSpotMap().entrySet()) {
                System.out.print(parkingSpot.getValue().getIsOccupied().get());
                System.out.print(" | ");
            }
            System.out.println();
        }
    }
}
