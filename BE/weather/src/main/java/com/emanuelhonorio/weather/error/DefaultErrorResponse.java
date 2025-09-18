package com.emanuelhonorio.weather.error;

public record DefaultErrorResponse(
        String error,
        String message,
        int status
) { }