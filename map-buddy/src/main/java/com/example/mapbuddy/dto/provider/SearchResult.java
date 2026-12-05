package com.example.mapbuddy.dto.provider;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SearchResult(
        String formatted,
        Double lat,
        Double lon,
        String city,
        String country
) {}