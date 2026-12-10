package com.huzaifah.weather_service.repository;

import com.huzaifah.weather_service.dto.GeocodingResponse;
import com.huzaifah.weather_service.dto.GeocodingResult;
import com.huzaifah.weather_service.model.CityCoordinates;
import com.huzaifah.weather_service.model.NoCityCoordinates;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Slf4j //gives us the log object
@Repository //spring creates and manages this class
@RequiredArgsConstructor //makes constructor for final fields
public class GeocodingRepository {

    private static final String SEARCH_PATH = "/v1/search";
    private static final int MAX_RESULTS = 10;
    private static final String UK_COUNTRY_CODE = "GB";

    private final RestClient geocodingRestClient; //restclient bean from OpenMeteoConfig

    public CityCoordinates searchCity(String cityName) {
        log.info("Calling Open-Meteo geocoding for city: {}", cityName);

        try {
            GeocodingResponse response = geocodingRestClient.get() //GET request
                    .uri(uriBuilder -> uriBuilder //builds url on top of base url
                            .path(SEARCH_PATH)
                            .queryParam("name", cityName)
                            .queryParam("count", MAX_RESULTS)
                            .queryParam("countryCode", UK_COUNTRY_CODE) //only uk results from api
                            .build())
                    .retrieve() //sends the request
                    .body(GeocodingResponse.class); //turns json into dto

            if (response == null || response.results() == null || response.results().isEmpty()) { //no city found
                log.info("No UK location found for city: {}", cityName);
                return new NoCityCoordinates(cityName);
            }

            GeocodingResult first = response.results().get(0); //top result
            log.info("Found {} at lat={}, lon={}", first.name(), first.latitude(), first.longitude());
            return new CityCoordinates(first.name(), first.latitude(), first.longitude()); //dto to model

        } catch (RestClientException e) { //api down or returned an error
            log.error("Open-Meteo geocoding call failed for {}", cityName, e);
            return new NoCityCoordinates(cityName); //null object instead of exception
        }
    }
}