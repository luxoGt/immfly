package com.challenge.immfly.domain.model;

import java.util.UUID;

public record Category(UUID id,
                       String name,
                       UUID parentId) {
}
