package pl.city.cityaggregator.dto.Geoname;

public record GeoNameCity (
        String name,
        String countryCode,
        String countryName,
        String fclName,
        Long population
)
{
}
