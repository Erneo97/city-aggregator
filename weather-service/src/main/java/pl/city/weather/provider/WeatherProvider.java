package pl.city.weather.provider;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.city.weather.client.InfoplazaClient;
import pl.city.weather.dto.WeatherResponse;


@Service
@RequiredArgsConstructor
public class WeatherProvider {
    private final InfoplazaClient client;

    public WeatherResponse getWeather(double lat, double lon ) {
        return client.getForecast(lat, lon);
    }
}
