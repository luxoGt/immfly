package com.challenge.immfly.infrastructure.controller.web;

import com.challenge.immfly.application.FinishOrderUseCase;
import com.challenge.immfly.application.command.FinishOrderCommand;
import com.challenge.immfly.domain.model.Order;
import com.challenge.immfly.infrastructure.controller.web.mapper.OrderResponseMapper;
import com.challenge.immfly.infrastructure.controller.web.request.CreateOrderRequest;
import com.challenge.immfly.infrastructure.controller.web.request.FinishOrderRequest;
import com.challenge.immfly.infrastructure.controller.web.request.PaymentDetailsDto;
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
public class FinishOrderController {

    private final FinishOrderUseCase finishOrderUseCase;
    private final OrderResponseMapper orderResponseMapper;

    @PutMapping("/{orderId}/finish")
    @ResponseStatus(HttpStatus.OK)
    public OrderResponse finish(@PathVariable("orderId") @NotNull UUID orderId,
                                @RequestBody @NotNull FinishOrderRequest request) {
        final Order order = finishOrderUseCase.execute(new FinishOrderCommand(orderId,
                request.cardToken(),
                request.gateway()));
        return orderResponseMapper.toOrderResponse(order);
    }
}
