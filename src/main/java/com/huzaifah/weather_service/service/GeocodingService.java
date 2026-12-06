package com.huzaifah.weather_service.service;

import com.huzaifah.weather_service.model.CityCoordinates;
import com.huzaifah.weather_service.model.NoCityCoordinates;
import com.huzaifah.weather_service.repository.GeocodingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j //gives us the log object
@RequiredArgsConstructor //makes constructor for final fields
@Service //spring creates and manages this class, holds business logic
public class GeocodingService {

    private final GeocodingRepository repository; //repo that calls the api

    public CityCoordinates resolveCoordinates(String cityName) {
        log.info("Resolving coordinates for city: {}", cityName);

        if (cityName == null || cityName.isBlank()) { //nothing to search
            log.info("Blank city name, nothing to search");
            return new NoCityCoordinates(cityName);
        }

        CityCoordinates coordinates = repository.searchCity(cityName);

        log.info("Resolved {} found={}", cityName, coordinates.isFound());
        return coordinates;
    }
}