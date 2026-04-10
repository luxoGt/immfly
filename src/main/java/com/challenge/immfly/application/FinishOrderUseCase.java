package com.challenge.immfly.application;

import com.challenge.immfly.application.command.FinishOrderCommand;
import com.challenge.immfly.domain.exception.InsufficientProductStockException;
import com.challenge.immfly.domain.exception.NoProductOrderException;
import com.challenge.immfly.domain.model.Order;
import com.challenge.immfly.domain.model.OrderStatus;
import com.challenge.immfly.domain.model.PaymentStatus;
import com.challenge.immfly.domain.model.Product;
import com.challenge.immfly.domain.port.OrderPort;
import com.challenge.immfly.domain.port.ProductPort;
import com.challenge.immfly.infrastructure.client.CreatePaymentDto;
import com.challenge.immfly.infrastructure.client.PaymentClient;
import com.challenge.immfly.infrastructure.client.PaymentResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@AllArgsConstructor
@Component
@Transactional
public class FinishOrderUseCase {

    private final PaymentClient paymentClient;
    private final OrderPort orderPort;
    private final ProductPort productPort;

    public Order execute(FinishOrderCommand command) {
        final Order order = orderPort.findByIdAndByStatus(command.orderId(), OrderStatus.OPEN.name());
        final Map<UUID, Integer> orderProductStock = buildTotalOrderStock(order.getProducts());
        removeStock(orderProductStock);
        final PaymentResponse response = chargePayment(command, order);
        updateOrder(command, order, response, orderProductStock);
        return orderPort.update(order);
    }

    private void updateOrder(FinishOrderCommand command,
                             Order order,
                             PaymentResponse response,
                             Map<UUID, Integer> orderProductStock) {
        order.getPaymentDetails().updateCardToken(command.cardToken());
        order.getPaymentDetails().updatePaymentGateway(command.gateway());
        order.getPaymentDetails().updatePaymentDate(Instant.now());
        if (!response.success()) {
            addStock(orderProductStock);
            order.getPaymentDetails().updatePaymentStatus(PaymentStatus.FAILED);
        } else {
            order.getPaymentDetails().updatePaymentId(response.paymentDto().get().id());
            order.updateOrderStatus(OrderStatus.FINISHED);
            order.getPaymentDetails().updatePaymentStatus(PaymentStatus.PAID);
        }
    }

    private PaymentResponse chargePayment(FinishOrderCommand command, Order order) {
        final CreatePaymentDto createPaymentDto = new CreatePaymentDto(command.cardToken(),
                command.gateway(),
                order.getTotalPrice(),
                order.getPriceCurrency());
        return  paymentClient.createPayment(createPaymentDto);
    }

    private void addStock(Map<UUID, Integer> orderProductStock) {
        for (Map.Entry<UUID, Integer> entry : orderProductStock.entrySet()) {
            productPort.updateStock(entry.getKey(), entry.getValue());
        }
    }

    private void removeStock(Map<UUID, Integer> orderProductStock) {
        for (Map.Entry<UUID, Integer> entry : orderProductStock.entrySet()) {
          productPort.updateStock(entry.getKey(), Math.negateExact(entry.getValue()));
        }
    }

    private Map<UUID, Integer> buildTotalOrderStock(List<Product> products) {
        if (products == null || products.isEmpty()) {
            throw new NoProductOrderException("The order does not contain any product");
        }

        final Map<UUID, Integer> totalStock = new HashMap<>();
        for (Product product : products) {
            if(product.stock() < 1){
                throw new InsufficientProductStockException(product.id().toString());
            }
            totalStock.put(product.id(), totalStock.getOrDefault(product.id(), 0) + 1);
        }

        return totalStock;
    }
}
