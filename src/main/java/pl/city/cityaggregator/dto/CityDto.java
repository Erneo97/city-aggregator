package pl.city.cityaggregator.dto;

import lombok.Builder;

@Builder
public record CityDto(
        String city,
        String country,
        String countryCode,
        Long population
) {
}
