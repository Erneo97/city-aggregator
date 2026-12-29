package pl.city.cityagregator.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import pl.city.cityagregator.dto.weather.WeatherDto;
import pl.city.cityagregator.dto.weather.WeatherInformation;

@Mapper(componentModel = "spring",  unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface WeatherMapper {
    WeatherInformation toInformation(WeatherDto weatherDto);
}
