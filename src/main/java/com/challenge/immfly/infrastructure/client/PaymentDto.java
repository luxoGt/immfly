package com.challenge.immfly.infrastructure.client;

import java.util.UUID;


public record PaymentDto(UUID id,
                         String cardToken,
                         BasePriceDto basePrice) {
}
