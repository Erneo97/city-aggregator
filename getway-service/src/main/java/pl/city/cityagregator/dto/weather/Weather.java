package pl.city.cityagregator.dto.weather;

public record Weather(
        Long time, // Unix timestamp (UTC) representing the day
        Integer uvIndex, // Maximum UV index for the day
        Double dewPoint, // Average dew point temperature in degrees Celsius for the day
        Double pressure, // Atmospheric pressure in hPa for the day
        Double windSpeed, // Average wind speed in m/s for the day
        String precipType, // Type of precipitation enum: ["rain", "snow", "sleet", "hail"]
        Double temperatureHigh, // Maximum temperature in degrees Celsius for the day
        Double temperatureLow, // Minimum temperature in degrees Celsius for the day
        Double apparentTemperature // Average apparent temperature in degrees Celsius for the day
) {
}
