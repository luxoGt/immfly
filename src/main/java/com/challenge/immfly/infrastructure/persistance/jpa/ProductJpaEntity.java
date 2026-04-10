package com.challenge.immfly.infrastructure.persistance.jpa;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

import static com.challenge.immfly.infrastructure.persistance.jpa.ProductJpaEntity.PRODUCTS_TABLE_NAME;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Builder
@Entity
@Table(name = PRODUCTS_TABLE_NAME)
@ToString
public class ProductJpaEntity extends AbstractJpaPersistableEntity {

    public static final String PRODUCTS_TABLE_NAME = "PRODUCTS";

    @Id
    @Column(name = "id")
    private UUID id;

    @NotNull
    @Column(name = "name")
    private String name;

    @NotNull
    @Column(name = "image_url")
    private String imageURL;

    @Column(name = "category_id")
    private UUID categoryId;

    @Column(name = "price_currency")
    private String priceCurrency;

    @Column(name = "price_amount")
    private BigDecimal priceAmount;

    @Column(name = "stock")
    @Min(0)
    private Integer stock;
}
