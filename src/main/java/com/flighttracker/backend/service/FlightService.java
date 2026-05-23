package com.flighttracker.backend.service;

import com.flighttracker.backend.client.BookingFlightClient;
import com.flighttracker.backend.client.DestinationClient;
import com.flighttracker.backend.dto.FlightLeg;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightService {

    private final DestinationClient destinationClient;
    private final BookingFlightClient bookingClient;

    public Object search(String type,
            String legs,
            String from,
            String to,
            String date) {

        if (type.equalsIgnoreCase("multistop")) {

            List<FlightLeg> parsedLegs = parseLegs(legs);

            return bookingClient.searchMultiStopFlights(
                    parsedLegs,
                    1,
                    1,
                    "BEST",
                    "ECONOMY",
                    "AED");
        }

        String fromId = extractId(destinationClient.search(from));
        String toId = extractId(destinationClient.search(to));

        return bookingClient.searchFlights(
                fromId,
                toId,
                date,
                null,
                "0",
                1,
                1,
                "BEST",
                "ECONOMY",
                "AED");
    }

    private String extractId(String json) {

        if (json == null)
            return null;

        int i = json.indexOf("id\":\"");
        if (i == -1)
            return null;

        int start = i + 5;
        int end = json.indexOf("\"", start);

        return json.substring(start, end);
    }

    private List<FlightLeg> parseLegs(String legs) {

        if (legs == null || legs.isBlank()) {
            throw new IllegalArgumentException("legs is required for multistop");
        }

        return Arrays.stream(legs.split(";"))
                .map(part -> part.split("\\|"))
                .map(arr -> {

                    String fromCity = arr[0].trim();
                    String toCity = arr[1].trim();
                    String date = arr[2].trim();

                    String fromId = extractId(destinationClient.search(fromCity));
                    String toId = extractId(destinationClient.search(toCity));

                    return new FlightLeg(fromId, toId, date);
                })
                .toList();
    }
}