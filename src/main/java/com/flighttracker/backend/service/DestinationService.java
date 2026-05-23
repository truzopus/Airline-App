package com.flighttracker.backend.service;

import com.flighttracker.backend.client.DestinationClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DestinationService {

    private final DestinationClient client;

    public String resolve(String query) {

        String response = client.search(query);

        System.out.println("🔥 DESTINATION RAW RESPONSE:");
        System.out.println(response);

        // TEMP: return raw for now
        // next step we will parse JSON properly
        return response;
    }
}