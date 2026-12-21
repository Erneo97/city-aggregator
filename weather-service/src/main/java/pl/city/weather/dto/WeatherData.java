package pl.city.weather.dto;

import java.util.List;

public record WeatherData (
        String location,
        String timezone,
        CurrentWeather currently,
        List<Weather> daily
) {
}
