package com.challenge.immfly.infrastructure.client;

import java.math.BigDecimal;

public record BasePriceDto (String currency,
                           BigDecimal amount){
}
