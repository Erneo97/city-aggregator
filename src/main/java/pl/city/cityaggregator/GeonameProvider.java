package pl.city.cityaggregator;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pl.city.cityaggregator.client.GeonamesClient;
import pl.city.cityaggregator.dto.Geoname.GeonameDto;


@Slf4j
@Service

public class GeonameProvider {
    private final GeonamesClient geonamesClient;

    private final String username;

    public GeonameProvider(GeonamesClient geonamesClient, `@Value("${geoname.api.username}") String username) {
        this.geonamesClient = geonamesClient;
        this.username = username;
    }

    public GeonameDto getCityByName(String name) {
        return geonamesClient.getCity(name, 1, "PL", 1, username);
    }

    public GeonameDto getCityByName(String name, String country, int maxRow) {
        return geonamesClient.getCity(name, 1, country, maxRow, username);
    }
}
