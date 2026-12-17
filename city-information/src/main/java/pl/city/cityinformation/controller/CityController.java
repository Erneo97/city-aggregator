package pl.city.cityinformation.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.city.cityinformation.dto.Geoname.GeoNameCity;
import pl.city.cityinformation.provider.GeonameProvider;


@RestController
@RequestMapping("/cities")
@RequiredArgsConstructor
public class CityController {
    private final GeonameProvider geonameProvider;

    @GetMapping("/{city}")
    public GeoNameCity getCity(@PathVariable("city") String city) {
        return geonameProvider.getCityByName(city);
    }
}
