package com.challenge.immfly.application.command;

import java.util.UUID;

public record FinishOrderCommand(UUID orderId,
                                 String cardToken,
                                 String gateway) {
}

