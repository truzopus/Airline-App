package com.flighttracker.backend.controller;

import com.flighttracker.backend.service.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
public class FlightController {

    private final FlightService flightService;

    @GetMapping("/search")
    public Object search(
            @RequestParam String type,
            @RequestParam(required = false) String legs,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(required = false) String date) {
        return flightService.search(type, legs, from, to, date);
    }
}