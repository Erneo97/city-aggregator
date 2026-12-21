package pl.city.weather.dto;

import java.util.List;

public record WeatherResponse (
        boolean success,
        WeatherData data
) {
}
