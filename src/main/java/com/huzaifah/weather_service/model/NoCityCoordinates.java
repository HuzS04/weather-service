package com.huzaifah.weather_service.model;

public class NoCityCoordinates extends CityCoordinates {

    public NoCityCoordinates(String cityName) {
        super(cityName, 0, 0);
    }

    @Override
    public boolean isFound() {
        return false;
    }
}