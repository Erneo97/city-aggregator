package pl.city.weather.dto;

import java.util.List;

public record WeatherResponse (
    List<Weather> daily
) {
}
