package pl.city.cityaggregator.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.city.cityaggregator.dto.CityDto;

@RestController
@RequestMapping("/cities")
@RequiredArgsConstructor
public class CityController {

    @GetMapping("/{city}")
    public CityDto getCity(@PathVariable("city") String city) {
        return CityDto.builder()
                .city(city)
                .country("Polska")
                .build();
    }
}
