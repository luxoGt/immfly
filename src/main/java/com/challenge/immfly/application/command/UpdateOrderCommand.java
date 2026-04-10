package com.challenge.immfly.application.command;

import java.util.List;
import java.util.UUID;

public record UpdateOrderCommand(UUID orderId,
                                 List<UUID> productIds,
                                 String email) {
}

