package com.challenge.immfly.infrastructure.persistance.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Builder
@Embeddable
@ToString
public class BuyerDetailsJpaEntity {

    @NotNull
    @Column(name = "email")
    private String email;

    @NotNull
    @Column(name = "seat_letter")
    private String seatLetter;

    @NotNull
    @Column(name = "seat_number")
    private String seatNumber;

}
