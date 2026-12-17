package pl.city.cityaggregator.dto.Geoname;

import java.util.List;

public record GeonameDto (
        int totalResultsCount,
        List<GeoNameCity> geonames
){
}
