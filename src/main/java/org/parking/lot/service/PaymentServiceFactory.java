package org.parking.lot.service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class PaymentServiceFactory {

    public static PaymentService getInstance(String paymentType) {

        log.info("Returning payment service object for type: {}", paymentType);
        return switch (paymentType.toLowerCase()) {
            case "upi" -> new UPIPaymentService();
            case "debit_card", "credit_card" ->
                    new CardPaymentService();
            default -> throw new IllegalArgumentException(
                    String.format("Payment type not supported: %s", paymentType));
        };
    }
}
