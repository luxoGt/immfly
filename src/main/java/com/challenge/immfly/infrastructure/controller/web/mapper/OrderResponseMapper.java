package com.challenge.immfly.infrastructure.controller.web.mapper;

import com.challenge.immfly.domain.model.BuyerDetails;
import com.challenge.immfly.domain.model.Order;
import com.challenge.immfly.domain.model.PaymentDetails;
import com.challenge.immfly.infrastructure.controller.web.response.BuyerDetailsDto;
import com.challenge.immfly.infrastructure.controller.web.response.OrderResponse;
import com.challenge.immfly.infrastructure.controller.web.response.PaymentDetailsDto;
import org.springframework.stereotype.Component;

@Component
public class OrderResponseMapper {

    public OrderResponse toOrderResponse(Order order) {
        return new OrderResponse(order.getId(),
                order.getStatus().name(),
                getBuyerDetails(order.getBuyerDetails()),
                getPaymentDetails(order),
                order.getProducts()
        );
    }

    private static PaymentDetailsDto getPaymentDetails(Order order) {
        final PaymentDetails paymentDetails = order.getPaymentDetails();
        return new PaymentDetailsDto(
                paymentDetails.getPaymentStatus() != null ? paymentDetails.getPaymentStatus().name() : null,
                paymentDetails.getPaymentDate(),
                order.getTotalPrice(),
                order.getPriceCurrency(),
                paymentDetails.getCardToken(),
                paymentDetails.getPaymentGateway());
    }

    private BuyerDetailsDto getBuyerDetails(BuyerDetails buyerDetails) {
        return new BuyerDetailsDto(buyerDetails.getEmail(),
                buyerDetails.getSeatLetter(),
                buyerDetails.getSeatNumber());
    }
}
