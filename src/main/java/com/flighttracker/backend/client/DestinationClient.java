package com.flighttracker.backend.client;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class DestinationClient {

    private final WebClient.Builder webClientBuilder;

    @Value("${booking.base-url}")
    private String baseUrl;

    @Value("${booking.api-key}")
    private String apiKey;

    @Value("${booking.api-host}")
    private String apiHost;

    public String search(String query) {

        WebClient client = webClientBuilder
                .baseUrl(baseUrl)
                .build();

        return client.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/v1/flights/searchDestination")
                        .queryParam("query", query)
                        .build())
                .header("x-rapidapi-key", apiKey)
                .header("x-rapidapi-host", apiHost)
                .header("Content-Type", "application/json")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}