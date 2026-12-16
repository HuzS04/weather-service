package com.huzaifah.weather_service.viewmodel;

import java.util.List;

public record TodayWeatherViewModel(
        String city,
        String date,
        String timezone,
        WeatherUnitsViewModel units,
        List<HourlyWeatherViewModel> hourly
) {
}
