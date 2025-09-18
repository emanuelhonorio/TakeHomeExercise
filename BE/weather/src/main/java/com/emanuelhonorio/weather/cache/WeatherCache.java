package com.emanuelhonorio.weather.cache;

import com.emanuelhonorio.weather.dto.WeatherResponseDTO;

public interface WeatherCache {
    WeatherResponseDTO get(String key);
    void put(String key, WeatherResponseDTO value);
}
