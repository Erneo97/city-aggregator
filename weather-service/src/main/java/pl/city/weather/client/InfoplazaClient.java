package pl.city.weather.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.city.weather.dto.WeatherResponse;
import pl.city.weather.factory.InfoplazaClientFallbackFactory;


@FeignClient(name = "city-aggregator", url = "${infoplaza.api.url}",
        fallbackFactory = InfoplazaClientFallbackFactory.class)
public interface InfoplazaClient {
    @GetMapping("/weather/forecast")
    WeatherResponse getForecast(@RequestParam("lat") double lat,
                                @RequestParam("lon") double lon,
                                @RequestParam("api_key") String apiKey
    );
}
