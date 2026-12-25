package pl.city.cityagregator.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.city.cityagregator.dto.weather.WeatherDto;
import pl.city.cityagregator.mapper.WeatherMapper;
import pl.city.cityagregator.provider.CityInformationProvider;
import pl.city.cityagregator.dto.AggreagtionInformation;
import pl.city.cityagregator.dto.cityinformation.CityInformation;
import pl.city.cityagregator.dto.MetaData;
import pl.city.cityagregator.mapper.CityMapper;
import pl.city.cityagregator.provider.WeatherInformationProvider;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/cities")
@RequiredArgsConstructor
@Slf4j
public class CityController {
    private final CityInformationProvider cityInformationProvider;
    private final WeatherInformationProvider weatherProvider;
    private final CityMapper cityMapper;
    private final WeatherMapper weatherMapper;

    @GetMapping("/{city}")
    public AggreagtionInformation getCity(@PathVariable("city") String city) {
        LocalDateTime date = LocalDateTime.now();
        List<String> source = new ArrayList<>();
        CityInformation information = cityInformationProvider.getCityByName(city);
        source.add(information.source());

        WeatherDto resqponseWeather = weatherProvider.getWeatherInformation(
                Double.valueOf(information.lat()),
                Double.valueOf(information.lng())
        );
        source.add(resqponseWeather.source());


        return AggreagtionInformation.builder()
                .cityInformation(cityMapper.toCity(information))
                .weather(weatherMapper.toInformation(resqponseWeather))
                .meta(MetaData.builder().requestedAt(date).sources(source).build())
                .build();
    }
}
