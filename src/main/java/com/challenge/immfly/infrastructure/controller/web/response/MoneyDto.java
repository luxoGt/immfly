package com.challenge.immfly.infrastructure.controller.web.response;

import java.math.BigDecimal;

public record MoneyDto(String currency,
                       BigDecimal price) {
}
