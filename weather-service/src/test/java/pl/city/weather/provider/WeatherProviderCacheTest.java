package pl.city.weather.provider;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.CacheManager;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import pl.city.common.exception.CityAggregatorException;
import pl.city.weather.client.InfoplazaClient;
import pl.city.weather.dto.WeatherData;
import pl.city.weather.dto.WeatherResponse;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
@ActiveProfiles("test")
class WeatherProviderCacheTest {
    private static final WeatherData WARSAW = new WeatherData("Warsaw", "Europe/Warsaw", null, List.of());
    private static final WeatherData KRAKOW = new WeatherData("Krakow", "Europe/Warsaw", null, List.of());

    @MockitoBean
    private InfoplazaClient client;
    @Autowired
    private WeatherProvider provider;
    @Autowired
    private CacheManager cacheManager;
    @Value("${infoplaza.api.key}")
    private String apiKey;

    @BeforeEach
    void clearCache() {
        cacheManager.getCache("weather").clear();
    }

    @Test
    void asksInfoplazaOnceForTheSamePlace() {
        when(client.getForecast(anyDouble(), anyDouble(), any())).thenReturn(new WeatherResponse(true, WARSAW));

        assertEquals(WARSAW, provider.getWeather(52.2298, 21.0118));
        assertEquals(WARSAW, provider.getWeather(52.2311, 21.0089));

        verifyApiCalls(1);
    }

    @Test
    void keepsDifferentPlacesSeparately() {
        when(client.getForecast(52.23, 21.01, apiKey)).thenReturn(new WeatherResponse(true, WARSAW));
        when(client.getForecast(50.06, 19.94, apiKey)).thenReturn(new WeatherResponse(true, KRAKOW));

        assertEquals(WARSAW, provider.getWeather(52.23, 21.01));
        assertEquals(KRAKOW, provider.getWeather(50.06, 19.94));

        verifyApiCalls(2);
    }

    @Test
    void doesNotCacheFailure() {
        when(client.getForecast(anyDouble(), anyDouble(), any()))
                .thenThrow(new CityAggregatorException(HttpStatus.SERVICE_UNAVAILABLE, "down"))
                .thenReturn(new WeatherResponse(true, WARSAW));

        assertThrows(CityAggregatorException.class, () -> provider.getWeather(52.23, 21.01));
        assertEquals(WARSAW, provider.getWeather(52.23, 21.01));

        verifyApiCalls(2);
    }

    private void verifyApiCalls(int count) {
        verify(client, times(count)).getForecast(anyDouble(), anyDouble(), any());
    }
}