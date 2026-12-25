package pl.city.cityinformation.provider;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import pl.city.cityinformation.client.GeonamesClient;
import pl.city.cityinformation.dto.Geoname.GeoNameCity;
import pl.city.cityinformation.exception.CityNotFoundException;

@Service
@Slf4j
public class GeonameProvider {
    private final GeonamesClient geonamesClient;

    private final String username;

    public GeonameProvider(GeonamesClient geonamesClient, @Value("${geoname.api.username}") String username) {
        this.geonamesClient = geonamesClient;
        this.username = username;
    }

    @Cacheable(cacheNames = "cities", key = "#name.trim().toLowerCase()", sync = true)
    public GeoNameCity getCityByName(String name) {
        log.info("Send request to GeoNames for city: {}", name);
        return geonamesClient.getCity(name, 1, 1, username).geonames().stream()
                .findFirst()
                .orElseThrow(() -> new CityNotFoundException(name));
    }
}
