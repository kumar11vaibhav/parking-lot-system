package org.parking.lot.service;

import org.parking.lot.enums.VehicleType;
import org.parking.lot.model.ParkingFareResponse;
import org.parking.lot.model.Ticket;

import java.time.LocalDateTime;

public interface ParkingLotService {
    Ticket parkVehicle(VehicleType vehicleType, String parkingLotId,
                       LocalDateTime entryTime, String vehicleNumber);
    void unParkVehicle(String parkingLotId, Ticket ticket);
    ParkingFareResponse getFare(Ticket ticket);
    boolean payFare(Ticket ticket, double fare, String paymentType);
}
