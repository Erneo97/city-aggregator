package pl.city.weather.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.city.weather.dto.WeatherResponse;


@FeignClient(name = "city-aggregator", url = "${infoplaza.api.url}", configuration = InfoplazaFeignConfig.class)
public interface InfoplazaClient {
    @GetMapping("/weather/forecast")
    WeatherResponse getForecast(@RequestParam("lat") double lat,
                                @RequestParam("lon") double lon);
}
