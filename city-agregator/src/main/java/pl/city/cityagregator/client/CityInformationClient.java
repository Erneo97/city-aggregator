package pl.city.cityagregator.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.city.cityagregator.dto.Geoname.GeoNameCity;


@FeignClient(name = "city-aggregator", url = "${cityInformation.api.url}")
public interface CityInformationClient {
    @GetMapping("/cities/{city}")
    GeoNameCity getCity(
            @RequestParam("city") String city,
            @RequestParam(value = "fuzzy") int fuzzy,
            @RequestParam(value = "maxRow") int maxRow,
            @RequestParam(value = "userName") String userName
    );
}
