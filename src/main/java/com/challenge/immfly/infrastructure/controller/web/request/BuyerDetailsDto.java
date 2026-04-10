package com.challenge.immfly.infrastructure.controller.web.request;

import jakarta.validation.constraints.NotNull;

public record BuyerDetailsDto(String email,
                              @NotNull String seatLetter,
                              @NotNull String seatNumber) {
}
