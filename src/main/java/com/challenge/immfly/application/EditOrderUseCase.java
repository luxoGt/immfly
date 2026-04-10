package com.challenge.immfly.application;

import com.challenge.immfly.application.command.UpdateOrderCommand;
import com.challenge.immfly.domain.exception.InsufficientProductStockException;
import com.challenge.immfly.domain.model.Order;
import com.challenge.immfly.domain.model.OrderStatus;
import com.challenge.immfly.domain.model.Product;
import com.challenge.immfly.domain.port.OrderPort;
import com.challenge.immfly.domain.port.ProductPort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Component
@Transactional
public class EditOrderUseCase {

    private final OrderPort orderPort;
    private final ProductPort productPort;

    public Order execute(UpdateOrderCommand command) {
        final Order order = orderPort.findByIdAndByStatus(command.orderId(), OrderStatus.OPEN.name());
        updateOrder(order, command);
        return  orderPort.update(order);
    }

    private void updateOrder(Order order,
                             UpdateOrderCommand command) {
        List<Product> newProducts = getProducts(command.productIds());
        order.updateProducts(newProducts);
        order.getBuyerDetails().updateEmail(command.email());
    }

    private List<Product> getProducts(List<UUID> newProductIds) {
        if (newProductIds == null || newProductIds.isEmpty()) {
            return List.of();
        }
        final List<Product> products = new ArrayList<>();
        for (UUID productId : newProductIds) {
            Product product = productPort.findById(productId);
            if (product.stock() < 1) {
                throw new InsufficientProductStockException(productId.toString());
            }
            products.add(product);
        }
        return products;
    }
}
