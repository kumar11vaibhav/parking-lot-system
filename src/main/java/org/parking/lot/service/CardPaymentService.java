package org.parking.lot.service;

import lombok.extern.slf4j.Slf4j;
import org.parking.lot.model.Ticket;

@Slf4j
public class CardPaymentService implements PaymentService {
    @Override
    public boolean pay(Ticket ticket, double fare) {
        log.info("Card payment of amount {} successful for ticket: {}",
                fare, ticket.getId());
        return true;
    }
}
