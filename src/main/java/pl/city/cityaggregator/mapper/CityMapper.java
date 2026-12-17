package pl.city.cityaggregator.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pl.city.cityaggregator.dto.CityDto;
import pl.city.cityaggregator.dto.Geoname.GeoNameCity;
import pl.city.cityaggregator.dto.Geoname.GeonameDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CityMapper {
    default CityDto toCity(GeonameDto dto) {
        if (dto.geonames() == null || dto.geonames().isEmpty()) {
            return null;
        }
        return toCity(dto.geonames().get(0));
    }

    @Mapping(target = "city", source = "name")
    @Mapping(target = "country", source = "countryName")
    @Mapping(target = "countryCode", source = "countryCode")
    @Mapping(target = "population", source = "population")
    CityDto toCity(GeoNameCity city);
}
