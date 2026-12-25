package pl.city.weather.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import pl.city.weather.dto.WeatherData;
import pl.city.weather.dto.WeatherDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface WeatherMapper {
    WeatherDto toDto(WeatherData weather, String source);
}
