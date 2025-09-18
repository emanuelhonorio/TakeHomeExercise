package com.emanuelhonorio.weather.error.exception;

public class LocationServiceException extends RuntimeException {
    public LocationServiceException(String message) {
        super(message);
    }
}
