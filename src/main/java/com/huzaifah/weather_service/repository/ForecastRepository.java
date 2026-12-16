package com.huzaifah.weather_service.repository;

import com.huzaifah.weather_service.dto.ForecastResponse;
import com.huzaifah.weather_service.model.CityCoordinates;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;

@Slf4j //gives us the log object
@Repository //spring creates and manages this class
@RequiredArgsConstructor //makes constructor for final fields
public class ForecastRepository {

    private static final String FORECAST_PATH = "/v1/forecast";
    private static final String HOURLY_VARIABLES = "temperature_2m,relative_humidity_2m,precipitation,wind_speed_10m,weather_code"; //readings we ask for
    private static final int FORECAST_DAYS = 1; //today only
    private static final String UK_TIMEZONE = "Europe/London"; //times in uk local time

    private final RestClient forecastRestClient; //forecast restclient bean from OpenMeteoConfig, name must match

    public ForecastResponse getTodayForecast(CityCoordinates coordinates) {
        log.info("Calling Open-Meteo forecast for {} at lat={}, lon={}",
                coordinates.getCityName(), coordinates.getLatitude(), coordinates.getLongitude());

        ForecastResponse response = forecastRestClient.get() //GET request
                .uri(uriBuilder -> uriBuilder //builds url on top of base url
                        .path(FORECAST_PATH)
                        .queryParam("latitude", coordinates.getLatitude()) //from geocoding
                        .queryParam("longitude", coordinates.getLongitude()) //from geocoding
                        .queryParam("hourly", HOURLY_VARIABLES)
                        .queryParam("forecast_days", FORECAST_DAYS)
                        .queryParam("timezone", UK_TIMEZONE)
                        .build())
                .retrieve() //sends the request
                .body(ForecastResponse.class); //turns json into dto

        log.info("Open-Meteo forecast received for {}", coordinates.getCityName());
        return response;
    }
}