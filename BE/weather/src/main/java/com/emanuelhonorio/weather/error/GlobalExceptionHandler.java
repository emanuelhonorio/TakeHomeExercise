package com.emanuelhonorio.weather.error;

import com.emanuelhonorio.weather.error.exception.LocationNotFoundException;
import com.emanuelhonorio.weather.error.exception.LocationServiceException;
import com.emanuelhonorio.weather.error.exception.WeatherServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(LocationNotFoundException.class)
    public ResponseEntity<DefaultErrorResponse> handleLocationNotFound(LocationNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new DefaultErrorResponse(
                        "Location not found",
                        ex.getMessage(),
                        HttpStatus.NOT_FOUND.value()
                ));
    }

    @ExceptionHandler(LocationServiceException.class)
    public ResponseEntity<DefaultErrorResponse> handleLocationService(LocationServiceException ex) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                .body(new DefaultErrorResponse(
                        "Location service error",
                        ex.getMessage(),
                        HttpStatus.BAD_GATEWAY.value()
                ));
    }

    @ExceptionHandler(WeatherServiceException.class)
    public ResponseEntity<DefaultErrorResponse> handleWeatherService(WeatherServiceException ex) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                .body(new DefaultErrorResponse(
                        "Weather service error",
                        ex.getMessage(),
                        HttpStatus.BAD_GATEWAY.value()
                ));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<DefaultErrorResponse> handleGeneric(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new DefaultErrorResponse(
                        "Internal server error",
                        ex.getMessage(),
                        HttpStatus.INTERNAL_SERVER_ERROR.value()
                ));
    }
}