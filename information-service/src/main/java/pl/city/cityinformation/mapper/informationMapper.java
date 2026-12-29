package pl.city.cityinformation.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pl.city.cityinformation.dto.CityInformation;
import pl.city.cityinformation.dto.Geoname.GeoNameCity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface informationMapper {
    @Mapping(target = "city", source = "city.name")
    @Mapping(target = "country", source = "city.countryName")
    CityInformation toInformation(GeoNameCity city, String source);
}
