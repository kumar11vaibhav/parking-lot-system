package org.parking.lot.service;

import lombok.Setter;
import org.parking.lot.model.ParkingFareResponse;
import org.parking.lot.model.Ticket;

import java.util.Objects;

@Setter
public class ParkingFareManager {
    private PricingStrategy pricingStrategy;
    private static ParkingFareManager INSTANCE;

    private ParkingFareManager () {
    }

    public static synchronized ParkingFareManager getInstance(PricingStrategy pricingStrategy) {
        if (INSTANCE == null) {
            INSTANCE = new ParkingFareManager();
            INSTANCE.pricingStrategy = pricingStrategy;
        }
        return INSTANCE;
    }

    public ParkingFareResponse calculateFare(Ticket ticket) {
        return pricingStrategy.calculateFare(ticket);
    }

}
