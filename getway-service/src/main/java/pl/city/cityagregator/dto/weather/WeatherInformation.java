package pl.city.cityagregator.dto.weather;

import java.util.List;

public record WeatherInformation(
        CurrentWeather currently,
        List<Weather> daily
) {

}
