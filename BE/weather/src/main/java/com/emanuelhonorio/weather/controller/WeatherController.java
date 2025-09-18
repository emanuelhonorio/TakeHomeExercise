package com.emanuelhonorio.weather.controller;

import com.emanuelhonorio.weather.dto.CachedResult;
import com.emanuelhonorio.weather.dto.WeatherResponseDTO;
import com.emanuelhonorio.weather.service.WeatherService;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @Operation(summary = "Get weather by zipcode",
            description = "Returns current weather, today's max/min, and extended forecast")
    @ApiResponse(responseCode = "200", description = "Weather retrieved successfully")
    @ApiResponse(responseCode = "404", description = "Location not found")
    @ApiResponse(responseCode = "502", description = "External weather service error")
    @GetMapping("/{zipcode}")
    public ResponseEntity<?> getWeatherInfo(
            @Parameter(
                    example = "60653"
            )
            @PathVariable("zipcode") String zipCode) {
        CachedResult<WeatherResponseDTO> result = weatherService.getWeatherByZip(zipCode);

        // Cache hit indicator
        return ResponseEntity.ok()
                .header("X-Cache", result.fromCache() ? "HIT" : "MISS")
                .body(result.data());
    }
}
