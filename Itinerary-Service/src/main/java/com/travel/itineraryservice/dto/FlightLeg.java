package com.travel.itineraryservice.dto;

import java.time.OffsetDateTime;

public record FlightLeg(String carrier, String number, OffsetDateTime depart, OffsetDateTime arrive, int stops) {}