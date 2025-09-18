package com.emanuelhonorio.weather.service;

import com.emanuelhonorio.weather.client.LocationClient;
import com.emanuelhonorio.weather.client.WeatherClient;
import com.emanuelhonorio.weather.dto.CachedResult;
import com.emanuelhonorio.weather.dto.WeatherResponseDTO;
import com.emanuelhonorio.weather.cache.WeatherCache;
import org.springframework.stereotype.Service;

@Service
public class WeatherService {

    private final LocationClient locationClient;
    private final WeatherClient weatherClient;
    private final WeatherCache weatherCache;

    public WeatherService(LocationClient locationClient, WeatherClient weatherClient, WeatherCache weatherCache) {
        this.locationClient = locationClient;
        this.weatherClient = weatherClient;
        this.weatherCache = weatherCache;
    }

    public CachedResult<WeatherResponseDTO> getWeatherByZip(String zipcode) {
        // check cache
        WeatherResponseDTO cached = weatherCache.get(zipcode);
        if (cached != null) {
            return new CachedResult<>(cached, true);
        }

        // request APIS
        String[] latlon = locationClient.getLatLon(zipcode);
        WeatherResponseDTO response = weatherClient.getWeather(latlon[0], latlon[1], zipcode);

        // save in cache and return
        weatherCache.put(zipcode, response);
        return new CachedResult<>(response, false);
    }
}
