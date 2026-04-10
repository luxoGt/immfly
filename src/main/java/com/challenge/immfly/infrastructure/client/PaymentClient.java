package com.challenge.immfly.infrastructure.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Optional;

@Component
public class PaymentClient {

    private static final Logger logger = LoggerFactory.getLogger(PaymentClient.class);
    private final ObjectMapper mapper = new ObjectMapper();


    @Value("${app.httpClient.paymentGateway.url}")
    private String url;

    @Value("${app.httpClient.responseTimeout}")
    private Integer responseTimeout;

    private final HttpClient httpClient;

    public PaymentClient(HttpClient httpClient) {
        this.httpClient = httpClient;
    }


    public PaymentResponse createPayment(CreatePaymentDto createPaymentDto) {
        try {
            final HttpResponse response = httpClient.send(getHttpRequest(createPaymentDto),
                    HttpResponse.BodyHandlers.ofString());
            return processResponse(response);
        } catch (Exception e) {
            logger.error("Unnexpected error while creating the payment22222 " + e.getMessage());
        }
        return new PaymentResponse(false,
                Optional.empty());
    }

    private PaymentResponse processResponse(HttpResponse response) {
        if (response.statusCode() == 200) {
            try {
                return new PaymentResponse(true,
                        Optional.of(mapper.readValue(response.body().toString(), PaymentDto.class)));
            } catch (JsonProcessingException e) {
                logger.error("Error while parsing the response from payments {} ",response.body().toString());
                throw new RuntimeException(e);
            }
        } else {
            logger.error("Error from {} server ", response.statusCode());
            return new PaymentResponse(false,
                    Optional.empty());
        }
    }

    private HttpRequest getHttpRequest(CreatePaymentDto createPaymentDto) {
        try {
            String json = mapper.writeValueAsString(createPaymentDto);
            return HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(responseTimeout))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();
        } catch (JsonProcessingException e) {
            logger.error("Error while processing the requestBody " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
