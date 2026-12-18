package pl.city.cityagregator.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.city.cityagregator.CityInformationProvider;
import pl.city.cityagregator.dto.AggreagtionInformation;
import pl.city.cityagregator.dto.cityinformation.CityInformation;
import pl.city.cityagregator.dto.MetaData;
import pl.city.cityagregator.mapper.CityMapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/cities")
@RequiredArgsConstructor
@Slf4j
public class CityController {
    private final CityInformationProvider cityInformationProvider;
    private final CityMapper cityMapper;

    @GetMapping("/{city}")
    public AggreagtionInformation getCity(@PathVariable("city") String city) {
        LocalDateTime date = LocalDateTime.now();
        List<String> source = new ArrayList<>();
        CityInformation information = cityInformationProvider.getCityByName(city);
        source.add(information.source());

        // TODO: lat, lng use to wheter

        return AggreagtionInformation.builder()
                .cityInformation(cityMapper.toCity(information))
                .meta(MetaData.builder().requestedAt(date).sources(source).build())
                .build();
    }
}
