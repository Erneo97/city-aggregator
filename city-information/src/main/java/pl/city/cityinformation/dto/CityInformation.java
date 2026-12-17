package pl.city.cityinformation.dto;

public record CityInformation(
        String city,
        String country,
        String countryCode,
        Long population,
        String source
) {
}
