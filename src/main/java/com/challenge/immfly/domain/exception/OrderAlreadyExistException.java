package com.challenge.immfly.domain.exception;

import java.util.UUID;

public class OrderAlreadyExistException extends RuntimeException {

    public OrderAlreadyExistException(UUID id, String seatNumber, String seatLetter) {
        super("Already exists an Open order with " + id +
                " for seat number  " + seatNumber +
                " and seat letter " + seatLetter);
    }
}
