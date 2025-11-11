package org.parking.lot.service;

import org.parking.lot.enums.VehicleType;
import org.parking.lot.model.Ticket;

import java.time.LocalDateTime;

public class EntryGateService {

    private final ParkingLotServiceImpl parkingLotService = new ParkingLotServiceImpl();

    public Ticket performEntry(VehicleType vehicleType, String parkingLotId,
                               LocalDateTime entryTime, String vehicleNumber) {
        return parkingLotService.parkVehicle(vehicleType, parkingLotId,
                entryTime, vehicleNumber);
    }
}
