package com.challenge.immfly.infrastructure.persistance.jpa;


import jakarta.persistence.*;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static com.challenge.immfly.infrastructure.persistance.jpa.OrderJpaEntity.ORDER_TABLE_NAME;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Builder
@Entity
@Table(name = ORDER_TABLE_NAME)
@ToString
public class OrderJpaEntity extends AbstractJpaPersistableEntity {

    public static final String ORDER_TABLE_NAME = "ORDERS";

    @Id
    @Column(name = "id")
    private UUID id;

    @NotNull
    @Column(name = "status")
    private String status;

    @Embedded
    private BuyerDetailsJpaEntity buyerDetailsJpaEntity;

    @Embedded
    private PaymentDetailsJpaEntity paymentDetailsJpaEntity;

    @Convert(converter = StringListConverter.class)
    @Column(name = "products", nullable = false)
    private List<String> products = new ArrayList<>();
}
