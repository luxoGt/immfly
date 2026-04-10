package com.challenge.immfly.domain.model;

import java.net.URI;
import java.util.UUID;

public record Product(UUID id,
                      String name,
                      Integer stock,
                      URI imageUrl,
                      UUID categoryId,
                      Money money) {
}
