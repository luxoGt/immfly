package com.challenge.immfly.infrastructure.controller.web.response;

import com.challenge.immfly.domain.model.Product;

import java.util.List;
import java.util.UUID;

public record OrderResponse(UUID id,
                            String status,
                            BuyerDetailsDto buyerDetails,
                            PaymentDetailsDto paymentDetails,
                            List<Product> products) {
}
