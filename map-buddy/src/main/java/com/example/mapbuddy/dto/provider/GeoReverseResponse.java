package com.example.mapbuddy.dto.provider;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GeoReverseResponse(
        List<ReverseResult> results
) {}