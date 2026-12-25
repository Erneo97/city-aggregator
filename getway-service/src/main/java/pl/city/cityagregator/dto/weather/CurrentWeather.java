package pl.city.cityagregator.dto.weather;

public record CurrentWeather(
        long time,                    // Unix timestamp (w sekundach)
        String icon,                  // Kod ikony, np. "MM"
        String iconExtended,          // Rozszerzony kod ikony, np. "D001N"
        Double temperature,           // Temperatura w °C
        Double apparentTemperature,   // Temperatura odczuwalna w °C
        Double dewPoint,              // Punkt rosy w °C
        Double humidity,              // Wilgotność 0–1 (0.96 = 96%)
        Double pressure,              // Ciśnienie w hPa
        Double windSpeed,             // Prędkość wiatru w m/s
        Double windGust,              // Porywy wiatru w m/s, może być null
        Double windBearing,           // Kierunek wiatru w stopniach
        Double cloudCover,            // Zachmurzenie 0–1
        Double visibility,            // Widoczność, prawdopodobnie w metrach
        Double precipIntensity,       // Intensywność opadów, może być null
        Double precipProbability,     // Prawdopodobieństwo opadów 0–1, może być null
        Double nearestStormDistance,  // Odległość do najbliższej burzy, prawdopodobnie w km
        Double nearestStormBearing    // Kierunek najbliższej burzy w stopniach
) {
}
