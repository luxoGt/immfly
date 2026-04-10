package com.challenge.immfly.infrastructure.client;

import java.util.Optional;

public record PaymentResponse (boolean success,
                               Optional<PaymentDto> paymentDto){
}
