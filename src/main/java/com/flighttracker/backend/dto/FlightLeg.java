package com.flighttracker.backend.dto;

public record FlightLeg(
        String fromId,
        String toId,
        String date) {
}