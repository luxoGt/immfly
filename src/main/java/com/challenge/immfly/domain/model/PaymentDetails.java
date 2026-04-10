package com.challenge.immfly.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentDetails {

    private String cardToken;
    private UUID paymentId;
    private PaymentStatus paymentStatus;
    private Instant paymentDate;
    private String paymentGateway;

    public void updatePaymentId(UUID paymentId) {
        this.paymentId = paymentId;
    }

    public void updatePaymentDate(Instant paymentDate) {
        this.paymentDate = paymentDate;
    }

    public void updatePaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public void updateCardToken(String cardToken) {
        this.cardToken = cardToken;
    }

    public void updatePaymentGateway(String paymentGateway) {
        this.paymentGateway = paymentGateway;
    }
}
