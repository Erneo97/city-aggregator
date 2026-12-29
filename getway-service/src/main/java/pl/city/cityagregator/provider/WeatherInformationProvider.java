package pl.city.cityagregator.provider;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.city.cityagregator.client.WeatherClient;
import pl.city.cityagregator.dto.weather.WeatherDto;


@RequiredArgsConstructor
@Service
public class WeatherInformationProvider {
    private final WeatherClient weatherClient;

    public WeatherDto getWeatherInformation(Double lat, Double lon) {
        return weatherClient.getWeather(lat, lon);
    }
}