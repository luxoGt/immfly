package com.challenge.immfly.application;

import com.challenge.immfly.application.command.CreateOrderCommand;
import com.challenge.immfly.domain.exception.InsufficientProductStockException;
import com.challenge.immfly.domain.exception.OrderAlreadyExistException;
import com.challenge.immfly.domain.model.*;
import com.challenge.immfly.domain.port.OrderPort;
import com.challenge.immfly.domain.port.ProductPort;
import com.challenge.immfly.infrastructure.controller.web.request.BuyerDetailsDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Component
@Transactional
public class CreateOrderUseCase {

    private final OrderPort orderPort;
    private final ProductPort productPort;

    public Order execute(CreateOrderCommand command) {
        final Order order = new Order(UUID.randomUUID(),
                OrderStatus.OPEN,
                buildBuyerDetails(command.buyerDetailsDto()),
                new PaymentDetails(),
                retrieveProducts(command.productIds()));
        orderPort.findByLetterBySeatByStatus(command.buyerDetailsDto().seatNumber(),
                command.buyerDetailsDto().seatLetter(),
                OrderStatus.OPEN.name())
                .ifPresent(ord -> {throw new OrderAlreadyExistException(ord.getId(),
                        ord.getBuyerDetails().getSeatNumber(),
                        ord.getBuyerDetails().getSeatLetter());});
        return orderPort.create(order);
    }

    private BuyerDetails buildBuyerDetails(BuyerDetailsDto buyerDetailsDto) {
        return new BuyerDetails(buyerDetailsDto.email(),
                buyerDetailsDto.seatLetter(),
                buyerDetailsDto.seatNumber());
    }

    private List<Product> retrieveProducts(List<UUID> productIds) {
        if (productIds == null || productIds.isEmpty()) {
            return List.of();
        }
        final List<Product> products = new ArrayList<>();
        for (UUID productId : productIds) {
            Product product = productPort.findById(productId);
            if (product.stock() < 1) {
                throw new InsufficientProductStockException(productId.toString());
            }
            products.add(product);
        }
        return products;
    }
}
