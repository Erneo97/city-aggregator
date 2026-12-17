package pl.city.cityaggregator.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.city.cityaggregator.dto.Geoname.GeonameDto;


@FeignClient(name = "city-aggregator", url = "${geoname.api.url}")
public interface GeonamesClient {
    @GetMapping
    GeonameDto getCity(
            @RequestParam("name") String name,
            @RequestParam(value = "fuzzy") int fuzzy,
            @RequestParam(value = "country") String country,
            @RequestParam(value = "maxRow") int maxRow,
            @RequestParam(value = "userName") String userName
    );
}
