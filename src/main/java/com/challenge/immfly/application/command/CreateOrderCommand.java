package com.challenge.immfly.application.command;

import com.challenge.immfly.infrastructure.controller.web.request.BuyerDetailsDto;

import java.util.List;
import java.util.UUID;

public record CreateOrderCommand(List<UUID> productIds,
                                 BuyerDetailsDto buyerDetailsDto) {
}
