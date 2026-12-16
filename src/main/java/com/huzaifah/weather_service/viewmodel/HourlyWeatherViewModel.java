package com.huzaifah.weather_service.viewmodel;

public record HourlyWeatherViewModel(
        String time,
        Double temperature,
        Integer humidity,
        Double precipitation,
        Double windSpeed,
        Integer weatherCode
) {
}
