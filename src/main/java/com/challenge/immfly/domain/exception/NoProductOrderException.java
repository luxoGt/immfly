package com.challenge.immfly.domain.exception;

public class NoProductOrderException extends RuntimeException {
    public NoProductOrderException(String message) {
        super(message);
    }
}
