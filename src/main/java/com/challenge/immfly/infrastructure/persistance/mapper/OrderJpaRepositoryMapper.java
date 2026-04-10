package com.challenge.immfly.infrastructure.persistance.mapper;

import com.challenge.immfly.domain.exception.ProductNotFoundException;
import com.challenge.immfly.domain.model.*;
import com.challenge.immfly.infrastructure.persistance.jpa.BuyerDetailsJpaEntity;
import com.challenge.immfly.infrastructure.persistance.jpa.OrderJpaEntity;
import com.challenge.immfly.infrastructure.persistance.jpa.PaymentDetailsJpaEntity;
import com.challenge.immfly.infrastructure.persistance.repository.ProductJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@AllArgsConstructor
public class OrderJpaRepositoryMapper {

    private final ProductJpaRepository productJpaRepository;
    private final ProductJpaRepositoryMapper productJpaRepositoryMapper;

    public OrderJpaEntity merge(OrderJpaEntity orderJpaEntity,
                                Order order) {
        List<String> products = order.getProducts().stream()
                .map(product -> product.id().toString())
                .toList();
        orderJpaEntity.setStatus(order.getStatus().name());
        orderJpaEntity.setProducts(products);
        orderJpaEntity.getPaymentDetailsJpaEntity().setTotalPrice(order.getTotalPrice());
        orderJpaEntity.getPaymentDetailsJpaEntity().setPriceCurrency(order.getPriceCurrency());
        orderJpaEntity.getPaymentDetailsJpaEntity()
                .setPaymentStatus(order.getPaymentDetails().getPaymentStatus() != null ? order.getPaymentDetails().getPaymentStatus().name() : null);
        orderJpaEntity.getPaymentDetailsJpaEntity().setPaymentDate(order.getPaymentDetails().getPaymentDate());
        orderJpaEntity.getPaymentDetailsJpaEntity().setPaymentId(order.getPaymentDetails().getPaymentId());
        orderJpaEntity.getPaymentDetailsJpaEntity().setPaymentGateway(order.getPaymentDetails().getPaymentGateway());
        orderJpaEntity.getPaymentDetailsJpaEntity().setCardToken(order.getPaymentDetails().getCardToken());
        return orderJpaEntity;
    }

    public Order toOrder(OrderJpaEntity orderJpaEntity) {
        return new Order(orderJpaEntity.getId(),
                OrderStatus.valueOf(orderJpaEntity.getStatus()),
                toBuyerDetails(orderJpaEntity.getBuyerDetailsJpaEntity()),
                toPaymentDetails(orderJpaEntity.getPaymentDetailsJpaEntity()),
                toProducts(orderJpaEntity));
    }

    public OrderJpaEntity toOrderJpaEntity(Order order) {
        return new OrderJpaEntity(order.getId(),
                order.getStatus().name(),
                toBuyerDetailsJpaEntity(order.getBuyerDetails()),
                toPaymentDetailsJpaEntity(order),
                toProductsJpa(order));
    }

    private List<String> toProductsJpa(Order order) {
        if (order.getProducts() == null ||
                order.getProducts().isEmpty()) {
            return List.of();
        }
        return order.getProducts().stream()
                .map(product -> product.id().toString())
                .toList();
    }

    private List<Product> toProducts(OrderJpaEntity orderJpaEntity) {
        if (orderJpaEntity.getProducts() == null ||
                orderJpaEntity.getProducts().isEmpty()) {
            return List.of();
        }
        return orderJpaEntity.getProducts().stream()
                .map(productId -> productJpaRepository.findById(UUID.fromString(productId))
                        .orElseThrow(() -> new ProductNotFoundException(productId)))
                .map(productJpaRepositoryMapper::toProduct)
                .toList();
    }

    private BuyerDetails toBuyerDetails(BuyerDetailsJpaEntity buyerDetailsJpaEntity) {
        return new BuyerDetails(buyerDetailsJpaEntity.getEmail(),
                buyerDetailsJpaEntity.getSeatLetter(),
                buyerDetailsJpaEntity.getSeatNumber());
    }

    private PaymentDetails toPaymentDetails(PaymentDetailsJpaEntity paymentDetailsJpaEntity) {
        return new PaymentDetails(
                paymentDetailsJpaEntity.getCardToken(),
                paymentDetailsJpaEntity.getPaymentId(),
                paymentDetailsJpaEntity.getPaymentStatus() != null ? PaymentStatus.valueOf(paymentDetailsJpaEntity.getPaymentStatus()) : null,
                paymentDetailsJpaEntity.getPaymentDate(),
                paymentDetailsJpaEntity.getPaymentGateway()
        );
    }

    private BuyerDetailsJpaEntity toBuyerDetailsJpaEntity(BuyerDetails buyerDetails) {
        return new BuyerDetailsJpaEntity(buyerDetails.getEmail(),
                buyerDetails.getSeatLetter(),
                buyerDetails.getSeatNumber());
    }

    private PaymentDetailsJpaEntity toPaymentDetailsJpaEntity(Order order) {
        PaymentDetails paymentDetails = order.getPaymentDetails();
        return new PaymentDetailsJpaEntity(
                paymentDetails.getPaymentId(),
                order.getTotalPrice(),
                order.getPriceCurrency(),
                paymentDetails.getCardToken(),
                paymentDetails.getPaymentStatus() != null ? paymentDetails.getPaymentStatus().name() : null,
                paymentDetails.getPaymentDate(),
                paymentDetails.getPaymentGateway());
    }
}
