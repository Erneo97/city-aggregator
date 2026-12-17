package pl.city.cityaggregator.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.city.cityaggregator.GeonameProvider;
import pl.city.cityaggregator.dto.CityDto;
import pl.city.cityaggregator.mapper.CityMapper;

@RestController
@RequestMapping("/cities")
@RequiredArgsConstructor
public class CityController {
    private final GeonameProvider geonameProvider;
    private final CityMapper cityMapper;

    @GetMapping("/{city}")
    public CityDto getCity(@PathVariable("city") String city) {
        return cityMapper.toCity(
          geonameProvider.getCityByName(city)
        );
    }
}
