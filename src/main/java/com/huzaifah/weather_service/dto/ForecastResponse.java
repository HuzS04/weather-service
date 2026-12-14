package com.huzaifah.weather_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ForecastResponse(
        String timezone,
        @JsonProperty("hourly_units") ForecastUnits hourlyUnits,
        ForecastHourly hourly
) {
}
