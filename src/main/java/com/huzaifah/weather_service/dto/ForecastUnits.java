package com.huzaifah.weather_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true) //ignore JSON fields this class doesnt have
public record ForecastUnits(
        @JsonProperty("temperature_2m") String temperature,
        @JsonProperty("relative_humidity_2m") String humidity,
        String precipitation,
        @JsonProperty("wind_speed_10m") String windSpeed
) {
}
