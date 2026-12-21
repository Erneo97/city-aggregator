package pl.city.weather.provider;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pl.city.weather.client.InfoplazaClient;
import pl.city.weather.dto.WeatherData;


@Service
@Slf4j
public class WeatherProvider {
    private final InfoplazaClient client;
    private final String apiKey;

    public WeatherProvider(InfoplazaClient client, @Value("${infoplaza.api.key}") String apiKey) {
        this.client = client;
        this.apiKey = apiKey;
    }

    public WeatherData getWeather(double lat, double lon ) {
        log.info("Send request weather by client for lat: {}, lon: {}", lat, lon);
        return client.getForecast(lat, lon, apiKey).data();
    }
}
