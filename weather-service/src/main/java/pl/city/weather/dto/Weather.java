package pl.city.weather.dto;

public record Weather(
        int time, // Unix timestamp (UTC) representing the day
        int uvIndex, // Maximum UV index for the day
        double dewPoint, // Average dew point temperature in degrees Celsius for the day
        double pressure, // Atmospheric pressure in hPa for the day
        double windSpeed, // Average wind speed in m/s for the day
        String precipType, // Type of precipitation enum: ["rain", "snow", "sleet", "hail"]
        double temperatureHigh, // Maximum temperature in degrees Celsius for the day
        double temperatureLow, // Minimum temperature in degrees Celsius for the day
        double apparentTemperature // Average apparent temperature in degrees Celsius for the day
) {
}
