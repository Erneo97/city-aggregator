package pl.city.cityinformation.dto.Geoname;

public record GeoNameCity (
        String name,
        String countryCode,
        String countryName,
        String fclName,
        Long population,
        String lat,
        String lng
)
{
}
