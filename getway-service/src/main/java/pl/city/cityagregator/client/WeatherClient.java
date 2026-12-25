package pl.city.cityagregator.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.city.cityagregator.dto.weather.WeatherDto;

@FeignClient(name = "city-aggregator-weather", url = "${weatherInformation.api.url}")
public interface WeatherClient {
    @GetMapping("/weather")
    WeatherDto getWeather(
            @RequestParam("lat") Double lat,
            @RequestParam("lon") Double lon
    );
}
