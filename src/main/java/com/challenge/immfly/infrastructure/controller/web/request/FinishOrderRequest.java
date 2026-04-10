package com.challenge.immfly.infrastructure.controller.web.request;

import jakarta.validation.constraints.NotNull;

public record FinishOrderRequest(@NotNull String cardToken,
                                 @NotNull String gateway) {
}
