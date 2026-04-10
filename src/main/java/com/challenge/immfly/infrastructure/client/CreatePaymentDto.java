package com.challenge.immfly.infrastructure.client;

import java.math.BigDecimal;

public record CreatePaymentDto(String cardToken,
                               String paymentGateway,
                               BigDecimal totalPrice,
                               String currency) {
}
