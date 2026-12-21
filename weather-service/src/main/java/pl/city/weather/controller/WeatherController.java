package pl.city.weather.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.city.weather.dto.WeatherResponse;
import pl.city.weather.provider.WeatherProvider;

@RestController
@RequestMapping("/weather")
@RequiredArgsConstructor
public class WeatherController {
    private final WeatherProvider provider;

    @GetMapping
    public WeatherResponse weather(@RequestParam("lat") double lat,
                                   @RequestParam("lon") double lon){
        return provider.getWeather(lat, lon);
    }
}
