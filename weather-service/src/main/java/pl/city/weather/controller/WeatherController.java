package pl.city.weather.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.city.weather.dto.WeatherDto;
import pl.city.weather.mapper.WeatherMapper;
import pl.city.weather.provider.WeatherProvider;

@RestController
@RequestMapping("/weather")
@RequiredArgsConstructor
@Slf4j
public class WeatherController {
    private final WeatherProvider provider;
    private final WeatherMapper mapper;

    @Value("${service.name}")
    String serviceName;

    @GetMapping
    public WeatherDto weather(@RequestParam("lat") double lat,
                              @RequestParam("lon") double lon){
        log.info("New request for weather-service; parms: lat: {}, lon: {}", lat, lon);
        return mapper.toDto(provider.getWeather(lat, lon), serviceName);
    }
}