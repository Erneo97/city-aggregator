package pl.city.cityagregator.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.city.cityagregator.CityInformationProvider;
import pl.city.cityagregator.dto.CityDto;
import pl.city.cityagregator.mapper.CityMapper;

@RestController
@RequestMapping("/cities")
@RequiredArgsConstructor
public class CityController {
    private final CityInformationProvider cityInformationProvider;
    private final CityMapper cityMapper;

    @GetMapping("/{city}")
    public CityDto getCity(@PathVariable("city") String city) {
        return cityMapper.toCity(
          cityInformationProvider.getCityByName(city)
        );
    }
}
