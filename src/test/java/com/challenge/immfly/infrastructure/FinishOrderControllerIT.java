package com.challenge.immfly.infrastructure;

import com.challenge.immfly.common.WiremockIntegrationTestConfiguration;
import com.challenge.immfly.domain.model.OrderStatus;
import com.challenge.immfly.domain.model.PaymentStatus;
import com.challenge.immfly.infrastructure.controller.web.request.FinishOrderRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.tomakehurst.wiremock.client.WireMock;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.math.BigDecimal;
import java.util.UUID;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.springframework.http.HttpHeaders.CONTENT_TYPE;
import static org.springframework.http.HttpStatus.OK;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Sql(scripts = {"/db/create_order.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class FinishOrderControllerIT extends WiremockIntegrationTestConfiguration {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void shouldFinishTheOrder() throws Exception {

        final String cardToken = "2222";
        final String gateway = "a-gateway";
        final UUID orderId = UUID.fromString("73a9f159-d061-42ac-a166-575905692246");
        stubPaymentResponse("payment-response-ok.json");

        final HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("Content-Type", "application/json");

        final FinishOrderRequest request = new FinishOrderRequest(cardToken, gateway);

        final RequestBuilder finishRequestBuilder = MockMvcRequestBuilders
                .put("/api/v1/orders/{orderId}/finish", orderId.toString())
                .headers(httpHeaders)
                .content(objectMapper.writeValueAsString(request))
                .accept(MediaType.APPLICATION_JSON);


        mockMvc.perform(finishRequestBuilder)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(orderId.toString()))
                .andExpect(jsonPath("$.status").value(OrderStatus.FINISHED.name()))
                .andExpect(jsonPath("$.buyerDetails.email").value("email@gmail.com"))
                .andExpect(jsonPath("$.buyerDetails.seatLetter").value("A"))
                .andExpect(jsonPath("$.buyerDetails.seatNumber").value("1"))
                .andExpect(jsonPath("$.paymentDetails.paymentStatus").value(PaymentStatus.PAID.name()))
                .andExpect(jsonPath("$.paymentDetails.totalPrice").value(BigDecimal.valueOf(9)))
                .andExpect(jsonPath("$.paymentDetails.cardToken").value(cardToken))
                .andExpect(jsonPath("$.paymentDetails.gateway").value(gateway))
                .andExpect(jsonPath("$.paymentDetails.currencyPrice").value("EUR"));
    }

    @SneakyThrows
    private void stubPaymentResponse(String responseFileName) {
        stubFor(WireMock.post(urlPathEqualTo("/api/v1/payment-gateway"))
                .willReturn(aResponse()
                        .withStatus(OK.value())
                        .withHeader(CONTENT_TYPE, APPLICATION_JSON_VALUE)
                        .withBody(loadStub(responseFileName))));
    }

}
