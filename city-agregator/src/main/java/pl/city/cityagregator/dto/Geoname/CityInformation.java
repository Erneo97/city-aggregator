package pl.city.cityagregator.dto.Geoname;

public record CityInformation(
        String city,
        String country,
        String countryCode,
        Long population,
        String source
) {
}
