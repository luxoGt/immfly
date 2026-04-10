package com.challenge.immfly.domain.model;

import com.challenge.immfly.domain.exception.BuyerDetailsInvalidException;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
public class Order {

    private final UUID id;
    private OrderStatus status;
    private final BuyerDetails buyerDetails;
    private final PaymentDetails paymentDetails;
    private List<Product> products;

    public Order(UUID id,
                 OrderStatus status,
                 final BuyerDetails buyerDetails,
                 PaymentDetails paymentDetails,
                 List<Product> products) {

        validateFields(buyerDetails);
        this.id = id;
        this.status = status;
        this.buyerDetails = buyerDetails;
        this.paymentDetails = paymentDetails;
        this.products = products;
    }

    public void updateOrderStatus(OrderStatus status) {
        this.status = status;
    }

    public void updateProducts(List<Product> newProducts) {
        this.products = newProducts;
    }

    public BigDecimal getTotalPrice() {
        if (products == null || products.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return products.stream()
                .map(product -> product.money().price())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public String getPriceCurrency() {
        if (products == null || products.isEmpty()) {
            return null;
        }
        return products.getFirst().money().currency();
    }

    private void validateFields(BuyerDetails buyerDetails) {
        if (buyerDetails.getSeatLetter() == null ||
                buyerDetails.getSeatLetter().isEmpty()) {
            throw new BuyerDetailsInvalidException("Seat letter provided is not valid: " + buyerDetails.getSeatLetter());
        }
        if (buyerDetails.getSeatNumber() == null ||
                buyerDetails.getSeatNumber().isEmpty()) {
            throw new BuyerDetailsInvalidException("Seat letter number is not valid: " + buyerDetails.getSeatNumber());
        }
    }
}
