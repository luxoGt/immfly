package com.challenge.immfly.infrastructure.controller.web;

import com.challenge.immfly.application.EditOrderUseCase;
import com.challenge.immfly.application.command.UpdateOrderCommand;
import com.challenge.immfly.domain.model.Order;
import com.challenge.immfly.infrastructure.controller.web.mapper.OrderResponseMapper;
import com.challenge.immfly.infrastructure.controller.web.request.UpdateOrderRequest;
import com.challenge.immfly.infrastructure.controller.web.response.OrderResponse;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/api/v1/orders", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
public class EditOrderController {

    private final EditOrderUseCase editOrderUseCase;
    private final OrderResponseMapper orderResponseMapper;

    @PutMapping("/{orderId}")
    @ResponseStatus(HttpStatus.OK)
    public OrderResponse update(@PathVariable("orderId") @NotNull UUID orderId,
                                @RequestBody @NotNull UpdateOrderRequest updateOrderRequest) {
        final Order order = editOrderUseCase.execute(buildUpdateOrderCommand(orderId, updateOrderRequest));
        return orderResponseMapper.toOrderResponse(order);
    }

    private UpdateOrderCommand buildUpdateOrderCommand(UUID orderId,
                                                       UpdateOrderRequest updateOrderRequest) {
        return new UpdateOrderCommand(orderId,
                updateOrderRequest.productIds(),
                updateOrderRequest.email()
        );
    }
}
