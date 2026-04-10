package com.challenge.immfly.application;

import com.challenge.immfly.domain.exception.OrderNotFoundException;
import com.challenge.immfly.domain.model.Order;
import com.challenge.immfly.domain.model.OrderStatus;
import com.challenge.immfly.domain.port.OrderPort;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@AllArgsConstructor
@Component
@Transactional
public class CancelOrderUseCase {

    private final OrderPort orderPort;

    public Order execute(UUID orderId) {
        final Order order = orderPort.findByIdAndByStatus(orderId, OrderStatus.OPEN.name());
        order.updateOrderStatus(OrderStatus.DROPPED);
        return  orderPort.update(order);
    }
}
