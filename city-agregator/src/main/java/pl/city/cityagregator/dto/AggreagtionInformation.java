package pl.city.cityagregator.dto;

import lombok.Builder;

@Builder
public record AggreagtionInformation(
        CityDto cityInformation,
        MetaData meta
) {
}
