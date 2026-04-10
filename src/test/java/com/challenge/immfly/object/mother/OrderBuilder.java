package com.challenge.immfly.object.mother;

import com.challenge.immfly.domain.model.*;

import java.util.List;
import java.util.UUID;

public class OrderBuilder {

    private UUID id = UUID.randomUUID();
    private OrderStatus status = OrderStatus.OPEN;
    private BuyerDetails buyerDetails = new BuyerDetails("email", "C", "1");
    private PaymentDetails paymentDetails = new PaymentDetails();
    private List<Product> products = List.of();

    private OrderBuilder() {
    }

    public OrderBuilder withId(UUID id) {
        this.id = id;
        return this;
    }

    public OrderBuilder withStatus(OrderStatus status) {
        this.status = status;
        return this;
    }

    public OrderBuilder withBuyerDetails(BuyerDetails buyerDetails) {
        this.buyerDetails = buyerDetails;
        return this;
    }

    public OrderBuilder withPaymentDetails(PaymentDetails paymentDetails) {
        this.paymentDetails = paymentDetails;
        return this;
    }

    public OrderBuilder withProducts(List<Product> products) {
        this.products = products;
        return this;
    }


    public static OrderBuilder builder() {
        return new OrderBuilder();
    }

    public Order build() {
        return new Order(this.id,
                this.status,
                this.buyerDetails,
                this.paymentDetails,
                this.products);
    }
}
