package com.challenge.immfly.domain.model;

import java.math.BigDecimal;

public record Money(String currency,
                    BigDecimal price) {
}
