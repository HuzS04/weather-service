package com.huzaifah.weather_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true) //ignore JSON fields this class doesnt have
public record ForecastHourly(
        List<String> time,
        @JsonProperty("temperature_2m") List<Double> temperature,
        @JsonProperty("relative_humidity_2m") List<Integer> humidity,
        List<Double> precipitation,
        @JsonProperty("wind_speed_10m") List<Double> windSpeed,
        @JsonProperty("weather_code") List<Integer> weatherCode
) {
}