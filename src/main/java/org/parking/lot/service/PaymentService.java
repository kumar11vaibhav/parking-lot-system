package org.parking.lot.service;

import org.parking.lot.model.Ticket;

public interface PaymentService {

    boolean pay(Ticket ticket, double fare);
}
