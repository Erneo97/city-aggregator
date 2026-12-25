package pl.city.cityinformation.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.city.cityinformation.dto.Geoname.GeonameDto;
import pl.city.cityinformation.factory.GeonamesClientFallbackFactory;


@FeignClient(name = "city-aggregator", url = "${geoname.api.url}",
        fallbackFactory = GeonamesClientFallbackFactory.class)
public interface GeonamesClient {
    @GetMapping
    GeonameDto getCity(
            @RequestParam("name") String name,
            @RequestParam(value = "fuzzy") int fuzzy,
            @RequestParam(value = "maxRow") int maxRow,
            @RequestParam(value = "userName") String userName
    );
}
