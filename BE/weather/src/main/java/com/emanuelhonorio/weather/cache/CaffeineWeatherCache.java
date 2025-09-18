package com.emanuelhonorio.weather.cache;

import com.emanuelhonorio.weather.dto.WeatherResponseDTO;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class CaffeineWeatherCache implements WeatherCache {

    private final Cache<String, WeatherResponseDTO> cache;

    public CaffeineWeatherCache() {
        this.cache = Caffeine.newBuilder()
                .expireAfterWrite(Duration.ofMinutes(15))
                .maximumSize(1000)
                .build();
    }

    @Override
    public WeatherResponseDTO get(String key) {
        return cache.getIfPresent(key);
    }

    @Override
    public void put(String key, WeatherResponseDTO value) {
        cache.put(key, value);
    }
}