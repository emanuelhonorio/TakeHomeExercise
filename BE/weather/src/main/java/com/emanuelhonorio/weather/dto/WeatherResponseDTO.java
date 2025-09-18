package com.emanuelhonorio.weather.dto;

import java.util.List;

public record WeatherResponseDTO(
        double currentTemp,
        double todayMax,
        double todayMin,
        List<DailyForecastDTO> forecast
) { }