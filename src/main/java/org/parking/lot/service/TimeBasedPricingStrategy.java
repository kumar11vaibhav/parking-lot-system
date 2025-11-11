package org.parking.lot.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.parking.lot.model.ParkingFareResponse;
import org.parking.lot.repository.ParkingFareRepository;
import org.parking.lot.enums.VehicleType;
import org.parking.lot.model.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

@RequiredArgsConstructor
@Slf4j
public class TimeBasedPricingStrategy implements PricingStrategy {

    private final ParkingFareRepository parkingFareRepository;

    @Override
    public ParkingFareResponse calculateFare(Ticket ticket) {
        Duration duration = Duration.between(ticket.getEntryTime(),
                LocalDateTime.now());
        long hoursParked = duration.toHours();
        VehicleType vehicleType = ticket.getVehicle().getType();
        log.info("Vehicle: {}, hours parked: {}", ticket.getVehicle().getNumber(),
                hoursParked);
        double priceForParkedDuration =
                parkingFareRepository.getFarePerHour(vehicleType) * hoursParked;
        double totalFare = parkingFareRepository.getBaseFare(ticket.getVehicle().getType()) +
                priceForParkedDuration;

        return ParkingFareResponse.builder()
                .fare(totalFare)
                .hoursParked(hoursParked)
                .baseFare(parkingFareRepository.getBaseFare(vehicleType))
                .hourlyRate(parkingFareRepository.getFarePerHour(vehicleType))
                .build();
    }
}
