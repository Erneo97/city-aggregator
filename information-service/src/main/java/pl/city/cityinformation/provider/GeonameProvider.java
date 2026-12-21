package pl.city.cityinformation.provider;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pl.city.cityinformation.client.GeonamesClient;
import pl.city.cityinformation.dto.Geoname.GeoNameCity;
import pl.city.cityinformation.exception.CityNotFoundException;

@Service
public class GeonameProvider {
    private final GeonamesClient geonamesClient;

    private final String username;

    public GeonameProvider(GeonamesClient geonamesClient, @Value("${geoname.api.username}") String username) {
        this.geonamesClient = geonamesClient;
        this.username = username;
    }

    public GeoNameCity getCityByName(String name) {
        return geonamesClient.getCity(name, 1, 1, username).geonames().stream()
                .findFirst()
                .orElseThrow(() -> new CityNotFoundException(name));
    }

    public GeoNameCity getCityByName(String name, int maxRow) {
        return geonamesClient.getCity(name, 1, maxRow, username).geonames().stream()
                .findFirst()
                .orElseThrow(() -> new CityNotFoundException(name));
    }
}
