package com.challenge.immfly.infrastructure.controller.web.response;

import com.fasterxml.jackson.annotation.JsonAutoDetect;

import java.util.UUID;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public record CategoryResponse(UUID id,
                               String name,
                               UUID parentId) {}
