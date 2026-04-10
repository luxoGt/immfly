package com.challenge.immfly.infrastructure.controller.web;

import com.challenge.immfly.application.CreateOrderUseCase;
import com.challenge.immfly.application.command.CreateOrderCommand;
import com.challenge.immfly.domain.model.Order;
import com.challenge.immfly.infrastructure.controller.web.mapper.OrderResponseMapper;
import com.challenge.immfly.infrastructure.controller.web.request.CreateOrderRequest;
import com.challenge.immfly.infrastructure.controller.web.response.OrderResponse;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/api/v1/orders", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
public class CreateOrderController {

    private final CreateOrderUseCase createOrderUseCase;
    private final OrderResponseMapper orderResponseMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse create(@RequestBody @NotNull CreateOrderRequest createOrderRequest) {
        final CreateOrderCommand createOrderCommand = buildCreateOrderCommand(createOrderRequest);
        final Order order = createOrderUseCase.execute(createOrderCommand);
        return orderResponseMapper.toOrderResponse(order);
    }

    private CreateOrderCommand buildCreateOrderCommand(CreateOrderRequest createOrderRequest) {
        return new CreateOrderCommand(createOrderRequest.productIds(),
                createOrderRequest.buyerDetailsDto()
        );
    }
}
