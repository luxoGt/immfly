package com.challenge.immfly.infrastructure.persistance.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Builder
@Embeddable
@ToString
public class PaymentDetailsJpaEntity {


    @Column(name = "payment_id")
    private UUID paymentId;

    @NotNull
    @Column(name = "total_price")
    private BigDecimal totalPrice;

    @NotNull
    @Column(name = "price_currency")
    private String priceCurrency;

    @NotNull
    @Column(name = "card_token")
    private String cardToken;

    @NotNull
    @Column(name = "payment_status")
    private String paymentStatus;

    @NotNull
    @Column(name = "payment_date")
    private Instant paymentDate;

    @NotNull
    @Column(name = "payment_gateway")
    private String paymentGateway;

}
