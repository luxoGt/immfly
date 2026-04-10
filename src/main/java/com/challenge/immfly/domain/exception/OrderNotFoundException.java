package com.challenge.immfly.domain.exception;

import java.util.UUID;

public class OrderNotFoundException extends RuntimeException {

    public OrderNotFoundException(UUID id, String status) {
        super("Order with id: " + id + " and status " + status+ " not found");
    }

    public OrderNotFoundException(UUID id) {
        super("Order with id: " + id + " not found");
    }
}
