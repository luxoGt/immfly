package com.challenge.immfly.infrastructure.controller.web;

import com.challenge.immfly.application.CancelOrderUseCase;
import com.challenge.immfly.domain.model.Order;
import com.challenge.immfly.infrastructure.controller.web.mapper.OrderResponseMapper;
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
public class CancelOrderController {

    private final CancelOrderUseCase cancelOrderUseCase;
    private final OrderResponseMapper orderResponseMapper;

    @PutMapping("/{orderId}/cancel")
    @ResponseStatus(HttpStatus.OK)
    public OrderResponse update(@PathVariable("orderId") @NotNull UUID orderId) {
        final Order order = cancelOrderUseCase.execute(orderId);
        return orderResponseMapper.toOrderResponse(order);
    }
}
