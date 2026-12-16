package com.huzaifah.weather_service.viewmodel;

public record WeatherUnitsViewModel(
        String temperature,
        String humidity,
        String precipitation,
        String windSpeed
) {
}
