package org.parking.lot.service;

import lombok.extern.slf4j.Slf4j;
import org.parking.lot.enums.VehicleType;
import org.parking.lot.model.*;
import org.parking.lot.repository.ParkingLotRepository;

import java.time.LocalDateTime;
import java.util.MissingResourceException;
import java.util.Objects;

@Slf4j
public class ParkingLotServiceImpl implements ParkingLotService {

    private final ParkingLotRepository parkingLotRepository = new ParkingLotRepository();

    @Override
    public Ticket parkVehicle(VehicleType vehicleType, String parkingLotId,
                              LocalDateTime entryTime, String vehicleNumber) {
        ParkingLot parkingLot = parkingLotRepository.getParkingLot(parkingLotId);
        ParkingSpot parkingSpot = parkingLotRepository.getFirstUnOccupiedParkingSpot(parkingLot,
                vehicleType);
        try {
            if (Objects.isNull(parkingSpot)) {
                throw new MissingResourceException(
                        "Parking spot not empty for the given vehicle: " + vehicleNumber,
                        ParkingSpot.class.getName(),
                        vehicleNumber
                );
            }
            parkingSpot.parkVehicle();
            Vehicle vehicle = VehicleFactory.getInstance(vehicleType, vehicleNumber);
            return new Ticket(vehicle, entryTime, parkingSpot.getId());
        } catch (MissingResourceException exception) {
            log.error(exception.getMessage());
            return null;
        }
    }

    @Override
    public void unParkVehicle(String parkingLotId, Ticket ticket) {
        // TODO: Not liking to call this at every parking related action.
        ParkingLot parkingLot = parkingLotRepository.getParkingLot(parkingLotId);
        ParkingSpot occuppiedParkingSpot = parkingLotRepository.getParkingSpotById(parkingLot,
                ticket.getParkingSpotId());
        if (Objects.isNull(occuppiedParkingSpot)) {
            log.info("Parking spot not found for the given id: {}", ticket.getParkingSpotId());
            throw new MissingResourceException(
                    "Parking spot not found for the given id",
                    ParkingSpot.class.getName(),
                    ticket.getParkingSpotId()
            );
        }
        occuppiedParkingSpot.unParkVehicle();
    }

    @Override
    public ParkingFareResponse getFare(Ticket ticket) {
        return ParkingFareManager.getInstance(null).calculateFare(ticket);
    }

    @Override
    public boolean payFare(Ticket ticket, double fare, String paymentType) {
        PaymentService paymentService =
                PaymentServiceFactory.getInstance(paymentType);

        return paymentService.pay(ticket, fare);
    }
}
