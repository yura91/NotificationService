package com.example.notificationservice.service;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OrderHttpClient {

    private final RestClient restClient;

    public OrderHttpClient(RestClient orderRestClient) {
        this.restClient = orderRestClient;
    }

    public String sendConfirmation(String message) {
        return restClient.post()
                .uri("/orders/notification-confirmation")
                .contentType(MediaType.TEXT_PLAIN)
                .body(message)
                .retrieve()
                .body(String.class);
    }
}
