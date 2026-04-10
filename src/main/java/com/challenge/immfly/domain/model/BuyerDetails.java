package com.challenge.immfly.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class BuyerDetails {

    private String email;
    private final String seatLetter;
    private final String seatNumber;

    public void updateEmail(String email) {
        this.email = email;
    }
}
