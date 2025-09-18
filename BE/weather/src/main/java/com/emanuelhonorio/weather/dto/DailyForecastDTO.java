package com.emanuelhonorio.weather.dto;

public record DailyForecastDTO(
        String date,
        double maxTemp,
        double minTemp
) { }