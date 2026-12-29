package pl.city.cityagregator.dto;

import lombok.Builder;

@Builder
public record CityDto(
        String city,
        String country,
        String countryCode,
        Long population
) {
}
