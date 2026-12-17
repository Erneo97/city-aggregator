package pl.city.cityinformation.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.city.cityinformation.dto.CityInformation;
import pl.city.cityinformation.mapper.informationMapper;
import pl.city.cityinformation.provider.GeonameProvider;


@RestController
@RequestMapping("/cities")
@RequiredArgsConstructor
public class CityController {
    private final GeonameProvider geonameProvider;
    private final informationMapper mapper;

    @Value("${service.name}")
    private String serviceName;

    @GetMapping("/{city}")
    public CityInformation getCity(@PathVariable("city") String city) {
        return mapper.toInformation(geonameProvider.getCityByName(city),  serviceName);
    }
}
