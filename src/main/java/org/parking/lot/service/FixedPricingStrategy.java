package org.parking.lot.service;

import lombok.RequiredArgsConstructor;
import org.parking.lot.enums.VehicleType;
import org.parking.lot.model.ParkingFareResponse;
import org.parking.lot.model.Ticket;
import org.parking.lot.repository.ParkingFareRepository;

import java.time.Duration;
import java.time.LocalDateTime;

@RequiredArgsConstructor
public class FixedPricingStrategy implements PricingStrategy {

    private final ParkingFareRepository parkingFareRepository;

    @Override
    public ParkingFareResponse calculateFare(Ticket ticket) {
        VehicleType vehicleType = ticket.getVehicle().getType();
        double finalFare = parkingFareRepository.getFixedFare(vehicleType);
        Duration duration = Duration.between(ticket.getEntryTime(),
                LocalDateTime.now());
        long hoursParked = duration.toHours();
        return ParkingFareResponse.builder()
                .fare(finalFare)
                .hoursParked(hoursParked)
                .baseFare(parkingFareRepository.getFixedFare(vehicleType))
                .hourlyRate(0.0)
                .build();
    }
}
