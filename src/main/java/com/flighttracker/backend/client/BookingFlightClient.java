package com.flighttracker.backend.client;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.flighttracker.backend.dto.FlightLeg;

import java.time.Duration;
import java.util.List;

@Component
@RequiredArgsConstructor
public class BookingFlightClient {

    private final WebClient.Builder webClientBuilder;

    @Value("${booking.base-url}")
    private String baseUrl;

    @Value("${booking.api-key}")
    private String apiKey;

    @Value("${booking.api-host}")
    private String apiHost;

    public String searchFlights(
            String fromId,
            String toId,
            String departDate,
            String returnDate,
            String stops,
            Integer adults,
            Integer pageNo,
            String sort,
            String cabinClass,
            String currency) {

        WebClient client = webClientBuilder
                .baseUrl(baseUrl)
                .build();

        return client.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/v1/flights/searchFlights")
                        .queryParam("fromId", fromId)
                        .queryParam("toId", toId)
                        .queryParam("departDate", departDate)
                        .queryParam("returnDate", returnDate)
                        .queryParam("stops", stops)
                        .queryParam("pageNo", pageNo)
                        .queryParam("adults", adults)
                        .queryParam("sort", sort)
                        .queryParam("cabinClass", cabinClass)
                        .queryParam("currency_code", currency)
                        .build())
                .header("x-rapidapi-key", apiKey)
                .header("x-rapidapi-host", apiHost)
                .retrieve()
                .bodyToMono(String.class)
                .timeout(Duration.ofSeconds(10))
                .block();
    }

    public String searchMultiStopFlights(List<FlightLeg> legs,
            Integer pageNo,
            Integer adults,
            String sort,
            String cabinClass,
            String currency) {

        String legsParam = buildLegsParam(legs);

        WebClient client = webClientBuilder
                .baseUrl(baseUrl)
                .build();

        return client.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/v1/flights/searchFlightsMultiStops")
                        .queryParam("legs", legsParam)
                        .queryParam("pageNo", pageNo)
                        .queryParam("adults", adults)
                        .queryParam("sort", sort)
                        .queryParam("cabinClass", cabinClass)
                        .queryParam("currency_code", currency)
                        .build())
                .header("x-rapidapi-key", apiKey)
                .header("x-rapidapi-host", apiHost)
                .header("accept", "application/json")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    private String buildLegsParam(List<FlightLeg> legs) {

        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for (int i = 0; i < legs.size(); i++) {
            FlightLeg leg = legs.get(i);

            sb.append("{")
                    .append("'fromId':'").append(leg.fromId()).append("',")
                    .append("'toId':'").append(leg.toId()).append("',")
                    .append("'date':'").append(leg.date()).append("'")
                    .append("}");

            if (i < legs.size() - 1) {
                sb.append(",");
            }
        }

        sb.append("]");
        return sb.toString();
    }
}