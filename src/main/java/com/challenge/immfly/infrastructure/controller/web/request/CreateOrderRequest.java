package com.challenge.immfly.infrastructure.controller.web.request;

import java.util.List;
import java.util.UUID;


public record CreateOrderRequest(List<UUID> productIds,
                                 BuyerDetailsDto buyerDetailsDto) {
}
