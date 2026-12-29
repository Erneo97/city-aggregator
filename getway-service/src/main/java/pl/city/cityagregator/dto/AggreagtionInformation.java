package pl.city.cityagregator.dto;

import lombok.Builder;
import pl.city.cityagregator.dto.weather.WeatherInformation;

@Builder
public record AggreagtionInformation(
        CityDto cityInformation,
        WeatherInformation weather,
        MetaData meta
) {
}
