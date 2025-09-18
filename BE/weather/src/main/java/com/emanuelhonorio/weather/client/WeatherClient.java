package com.emanuelhonorio.weather.client;

import com.emanuelhonorio.weather.dto.DailyForecastDTO;
import com.emanuelhonorio.weather.dto.WeatherResponseDTO;
import com.emanuelhonorio.weather.error.exception.WeatherServiceException;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Component
public class WeatherClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherResponseDTO getWeather(String lat, String lon, String zipcode) {
        String url = String.format(
                "https://api.open-meteo.com/v1/forecast?latitude=%s&longitude=%s"
                        + "&current_weather=true"
                        + "&daily=temperature_2m_max,temperature_2m_min"
                        + "&timezone=auto",
                lat, lon
        );

        try {
            ResponseEntity<JsonNode> response = restTemplate.exchange(
                    url, HttpMethod.GET, new HttpEntity<>(new HttpHeaders()), JsonNode.class);

            JsonNode json = response.getBody();

            // current weather
            JsonNode current = json.get("current_weather");
            double currentTemp = current.get("temperature").asDouble();

            // daily forecast
            JsonNode daily = json.get("daily");
            List<DailyForecastDTO> forecasts = new ArrayList<>();
            for (int i = 0; i < daily.get("time").size(); i++) {
                forecasts.add(new DailyForecastDTO(
                        daily.get("time").get(i).asText(),
                        daily.get("temperature_2m_max").get(i).asDouble(),
                        daily.get("temperature_2m_min").get(i).asDouble()
                ));
            }

            return new WeatherResponseDTO(
                    currentTemp,
                    forecasts.get(0).maxTemp(),
                    forecasts.get(0).minTemp(),
                    forecasts
            );

        } catch (Exception e) {
            throw new WeatherServiceException("Error while fetching weather data for zipcode: " + zipcode);
        }
    }
}