package pl.city.cityagregator.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.city.cityagregator.CityInformationProvider;
import pl.city.cityagregator.dto.AggreagtionInformation;
import pl.city.cityagregator.dto.CityDto;
import pl.city.cityagregator.dto.MetaData;
import pl.city.cityagregator.mapper.CityMapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/cities")
@RequiredArgsConstructor
public class CityController {
    private final CityInformationProvider cityInformationProvider;
    private final CityMapper cityMapper;

    @GetMapping("/{city}")
    public AggreagtionInformation getCity(@PathVariable("city") String city) {
        LocalDateTime date = LocalDateTime.now();
        List<String> source = new ArrayList<>();
        CityDto information = cityMapper.toCity(
                cityInformationProvider.getCityByName(city)
        );
        source.add("GeoName");

        return AggreagtionInformation.builder()
                .cityInformation(information)
                .meta(MetaData.builder().requestedAt(date).sources(source).build())
                .build();
    }
}
