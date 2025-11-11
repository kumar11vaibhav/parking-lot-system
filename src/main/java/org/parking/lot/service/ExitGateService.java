package org.parking.lot.service;

import org.parking.lot.model.ParkingFareResponse;
import org.parking.lot.model.Ticket;

import java.time.LocalDateTime;


public class ExitGateService {

    private final ParkingLotServiceImpl parkingLotService = new ParkingLotServiceImpl();

    public ParkingFareResponse performExit(String parkingLotId, Ticket ticket) {
        parkingLotService.unParkVehicle(parkingLotId, ticket);
        return parkingLotService.getFare(ticket);
    }

    public boolean payFare(Ticket ticket, double fare, String paymentType) {
        return parkingLotService.payFare(ticket, fare, paymentType);
    }
}
