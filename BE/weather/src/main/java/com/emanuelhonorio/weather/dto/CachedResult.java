package com.emanuelhonorio.weather.dto;

public record CachedResult<T>(T data, boolean fromCache) {}
