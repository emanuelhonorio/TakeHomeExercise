package com.emanuelhonorio.weather.cache;

import com.emanuelhonorio.weather.dto.WeatherResponseDTO;

/**
 * Only for exemplification, I'm using CaffeineWeatherCache instead of Redis.
 *
 * @deprecated Use {@link CaffeineWeatherCache} instead.
 */
@Deprecated(since = "1.0", forRemoval = true)
public class RedisWeatherCache implements WeatherCache {

    @Override
    public WeatherResponseDTO get(String key) {
        return null;
    }

    @Override
    public void put(String key, WeatherResponseDTO value) {
    }
}