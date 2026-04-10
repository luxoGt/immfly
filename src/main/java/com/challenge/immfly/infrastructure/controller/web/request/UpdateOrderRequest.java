package com.challenge.immfly.infrastructure.controller.web.request;

import java.util.List;
import java.util.UUID;


public record UpdateOrderRequest(List<UUID> productIds,
                                 String email) {
}
