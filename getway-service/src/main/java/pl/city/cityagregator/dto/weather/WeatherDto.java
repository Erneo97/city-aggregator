package pl.city.cityagregator.dto.weather;

import java.util.List;

public record WeatherDto(
        String location,
        String timezone,
        CurrentWeather currently,
        List<Weather> daily,
        String source
) {
}
