package pl.city.weather.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.city.weather.dto.WeatherData;
import pl.city.weather.provider.WeatherProvider;

@RestController
@RequestMapping("/weather")
@RequiredArgsConstructor
@Slf4j
public class WeatherController {
    private final WeatherProvider provider;

    @GetMapping
    public WeatherData weather(@RequestParam("lat") double lat,
                               @RequestParam("lon") double lon){
        log.info("New request for weather-service; parms: lat: {}, lon: {}", lat, lon);
        return provider.getWeather(lat, lon);
    }
}
