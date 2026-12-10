package com.huzaifah.weather_service.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class CityCoordinates {

    private final String cityName;
    private final double latitude;
    private final double longitude;

    public boolean isFound() {
        return true;
    }
}
