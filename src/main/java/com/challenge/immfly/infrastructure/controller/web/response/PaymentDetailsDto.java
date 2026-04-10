package com.challenge.immfly.infrastructure.controller.web.response;

import java.math.BigDecimal;
import java.time.Instant;

public record PaymentDetailsDto(String paymentStatus,
                                Instant paymentDate,
                                BigDecimal totalPrice,
                                String currencyPrice,
                                String cardToken,
                                String gateway) {
}
