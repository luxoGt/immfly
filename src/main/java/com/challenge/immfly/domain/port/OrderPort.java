package com.challenge.immfly.domain.port;

import com.challenge.immfly.domain.model.Order;

import java.util.Optional;
import java.util.UUID;

public interface OrderPort {

    Order findByIdAndByStatus(UUID orderId, String status);
    Optional<Order> findByLetterBySeatByStatus(String number, String letter, String status);
    Order create(Order order);
    Order update(Order order);
}
