package pl.city.cityagregator;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pl.city.cityagregator.client.CityInformationClient;
import pl.city.cityagregator.dto.cityinformation.CityInformation;


@Slf4j
@Service

public class CityInformationProvider {
    private final CityInformationClient cityInformationCLient;

    private final String username;

    public CityInformationProvider(CityInformationClient cityInformationCLient, @Value("${cityInformation.api.url}") String username) {
        this.cityInformationCLient = cityInformationCLient;
        this.username = username;
    }

    public CityInformation getCityByName(String name) {
        return cityInformationCLient.getCity(name, 1, 1, username);
    }

    public CityInformation getCityByName(String name, int maxRow) {
        return cityInformationCLient.getCity(name, 1, maxRow, username);
    }
}
