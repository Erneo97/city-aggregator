package pl.city.cityagregator.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pl.city.cityagregator.dto.CityDto;
import pl.city.cityagregator.dto.cityinformation.CityInformation;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CityMapper {
    @Mapping(target = "city", source = "city.city")
    @Mapping(target = "country", source = "city.country")
    @Mapping(target = "countryCode", source = "city.countryCode")
    @Mapping(target = "population", source = "city.population")
    CityDto toCity(CityInformation city);
}
