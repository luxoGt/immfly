package com.challenge.immfly.infrastructure.controller.web.response;

import com.fasterxml.jackson.annotation.JsonAutoDetect;

import java.net.URI;
import java.util.UUID;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public record ProductResponse(UUID id,
                              String name,
                              Integer totalProducts,
                              URI imageUrl,
                              MoneyDto price) {}
