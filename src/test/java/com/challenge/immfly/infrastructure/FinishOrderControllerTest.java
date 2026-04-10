package com.challenge.immfly.infrastructure;

import com.challenge.immfly.application.FinishOrderUseCase;
import com.challenge.immfly.domain.model.Order;
import com.challenge.immfly.infrastructure.controller.web.FinishOrderController;
import com.challenge.immfly.infrastructure.controller.web.mapper.OrderResponseMapper;
import com.challenge.immfly.infrastructure.controller.web.request.FinishOrderRequest;
import com.challenge.immfly.infrastructure.controller.web.response.OrderResponse;
import com.challenge.immfly.object.mother.OrderBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

class FinishOrderControllerTest {


    private final OrderResponseMapper orderResponseMapper = mock(OrderResponseMapper.class);
    private final FinishOrderUseCase finishOrderUseCase = mock(FinishOrderUseCase.class);
    private final OrderResponse orderResponse = mock(OrderResponse.class);
    private FinishOrderController underTest;

    @BeforeEach
    public void setUp() {
        underTest = new FinishOrderController(finishOrderUseCase,
                orderResponseMapper);
    }

    @Test
    void shouldFinishTheOrder() {
        // given
        final UUID orderId = UUID.randomUUID();
        final String cardToken = "a-card-token";
        final String gateway = "a-gateway";
        final Order order = OrderBuilder.builder().build();

        final FinishOrderRequest request = new FinishOrderRequest(
                cardToken,
                gateway);
        given(orderResponseMapper.toOrderResponse(order)).willReturn(orderResponse);
        given(finishOrderUseCase.execute(any())).willReturn(order);

        //when
        OrderResponse response = underTest.finish(orderId,request);

        //then
        assertThat(response).isEqualTo(orderResponse);
    }
}
