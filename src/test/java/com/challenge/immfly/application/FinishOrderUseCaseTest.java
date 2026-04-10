package com.challenge.immfly.application;

import com.challenge.immfly.application.command.FinishOrderCommand;
import com.challenge.immfly.domain.exception.InsufficientProductStockException;
import com.challenge.immfly.domain.model.Order;
import com.challenge.immfly.domain.model.OrderStatus;
import com.challenge.immfly.domain.model.PaymentStatus;
import com.challenge.immfly.domain.model.Product;
import com.challenge.immfly.domain.port.OrderPort;
import com.challenge.immfly.domain.port.ProductPort;
import com.challenge.immfly.infrastructure.client.BasePriceDto;
import com.challenge.immfly.infrastructure.client.PaymentClient;
import com.challenge.immfly.infrastructure.client.PaymentDto;
import com.challenge.immfly.infrastructure.client.PaymentResponse;
import com.challenge.immfly.object.mother.OrderBuilder;
import com.challenge.immfly.object.mother.ProductBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.math.BigDecimal;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

class FinishOrderUseCaseTest {

    private final PaymentClient paymentClient = mock(PaymentClient.class);
    private final OrderPort orderPort = mock(OrderPort.class);
    private final ProductPort productPort = mock(ProductPort.class);
    private FinishOrderUseCase underTest;

    @BeforeEach
    public void setUp() {

        underTest = new FinishOrderUseCase(paymentClient,
                orderPort,
                productPort);
    }

    @Test
    void shouldFinishTheOrder() throws URISyntaxException {
        // given
        final UUID orderId = UUID.randomUUID();
        final String cardToken = "a-card-token";
        final String gateway = "a-gateway";
        final UUID paymentId = UUID.randomUUID();
        final Product product = ProductBuilder.builder().withStock(1).build();
        final List<Product> products = List.of(product);
        final FinishOrderCommand command = new FinishOrderCommand(orderId, cardToken, gateway);
        final Order order = OrderBuilder.builder()
                            .withProducts(products)
                            .build();
        final PaymentDto paymentDto = new PaymentDto(paymentId,
                cardToken,
                new BasePriceDto("EUR", BigDecimal.TEN));
        final PaymentResponse paymentResponse = new PaymentResponse(true, Optional.of(paymentDto));
        given(orderPort.findByIdAndByStatus(orderId, OrderStatus.OPEN.name())).willReturn(order);
        given(paymentClient.createPayment(any())).willReturn(paymentResponse);

        //when
        underTest.execute(command);

        //then
        verify(productPort, times(1)).updateStock(product.id(), product.stock()*-1);
        final ArgumentCaptor<Order> captor = ArgumentCaptor.forClass(Order.class);
        verify(orderPort, times(1)).update(captor.capture());

        final Order orderUpdated = captor.getValue();
        assertThat(orderUpdated.getPaymentDetails().getPaymentId()).isEqualTo(paymentId);
        assertThat(orderUpdated.getStatus()).isEqualTo(OrderStatus.FINISHED);
        assertThat(orderUpdated.getPaymentDetails().getPaymentStatus()).isEqualTo(PaymentStatus.PAID);

        assertThat(orderUpdated.getPaymentDetails().getCardToken()).isEqualTo(cardToken);
        assertThat(orderUpdated.getPaymentDetails().getPaymentGateway()).isEqualTo(gateway);
    }

    @Test
    void shouldNotFinishTheOrderWhenPaymentFails() throws URISyntaxException {
        // given
        final UUID orderId = UUID.randomUUID();
        final String cardToken = "a-card-token";
        final String gateway = "a-gateway";
        final Product product = ProductBuilder.builder().withStock(1).build();
        final List<Product> products = List.of(product);
        final FinishOrderCommand command = new FinishOrderCommand(orderId, cardToken, gateway);
        final Order order = OrderBuilder.builder()
                .withProducts(products)
                .build();
        final PaymentResponse paymentResponse = new PaymentResponse(false, Optional.empty());
        given(orderPort.findByIdAndByStatus(orderId, OrderStatus.OPEN.name())).willReturn(order);
        given(paymentClient.createPayment(any())).willReturn(paymentResponse);

        //when
        underTest.execute(command);

        //then
        verify(productPort, times(1)).updateStock(product.id(), product.stock()*-1);
        verify(productPort, times(1)).updateStock(product.id(), product.stock());

        final ArgumentCaptor<Order> captor = ArgumentCaptor.forClass(Order.class);
        verify(orderPort, times(1)).update(captor.capture());

        final Order orderUpdated = captor.getValue();
        assertThat(orderUpdated.getStatus()).isEqualTo(OrderStatus.OPEN);
        assertThat(orderUpdated.getPaymentDetails().getPaymentStatus()).isEqualTo(PaymentStatus.FAILED);

        assertThat(orderUpdated.getPaymentDetails().getCardToken()).isEqualTo(cardToken);
        assertThat(orderUpdated.getPaymentDetails().getPaymentGateway()).isEqualTo(gateway);
    }

    @Test
    void shouldNotFinishTheOrderWhenNotEnoughStock() throws URISyntaxException {
        // given
        final UUID orderId = UUID.randomUUID();
        final String cardToken = "a-card-token";
        final String gateway = "a-gateway";
        final Product product = ProductBuilder.builder().build();
        final List<Product> products = List.of(product);
        final FinishOrderCommand command = new FinishOrderCommand(orderId, cardToken, gateway);
        final Order order = OrderBuilder.builder()
                .withProducts(products)
                .build();
        given(orderPort.findByIdAndByStatus(orderId, OrderStatus.OPEN.name())).willReturn(order);

        //when
        assertThrows(InsufficientProductStockException.class, () ->  {
            underTest.execute(command);
        });

        //then
        verify(paymentClient, times(0)).createPayment(any());
    }
}
