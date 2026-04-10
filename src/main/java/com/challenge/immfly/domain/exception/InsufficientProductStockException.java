package com.challenge.immfly.domain.exception;

public class InsufficientProductStockException extends RuntimeException {

    public InsufficientProductStockException(String id) {
        super("Product with id: " + id + " has not enough stock");
    }
}
