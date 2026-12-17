package pl.city.cityagregator.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pl.city.cityagregator.dto.CityDto;
import pl.city.cityagregator.dto.Geoname.GeoNameCity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CityMapper {
    @Mapping(target = "city", source = "name")
    @Mapping(target = "country", source = "countryName")
    @Mapping(target = "countryCode", source = "countryCode")
    @Mapping(target = "population", source = "population")
    CityDto toCity(GeoNameCity city);
}
