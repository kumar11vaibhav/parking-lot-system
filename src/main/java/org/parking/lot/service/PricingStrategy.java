package org.parking.lot.service;

import org.parking.lot.model.ParkingFareResponse;
import org.parking.lot.model.Ticket;

public interface PricingStrategy {

    ParkingFareResponse calculateFare(Ticket ticket);
}
