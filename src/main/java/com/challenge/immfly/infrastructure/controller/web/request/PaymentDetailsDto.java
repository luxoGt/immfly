package com.challenge.immfly.infrastructure.controller.web.request;

import jakarta.validation.constraints.NotNull;

public record PaymentDetailsDto(@NotNull String cardToken,
                                @NotNull String gateway) {
}
