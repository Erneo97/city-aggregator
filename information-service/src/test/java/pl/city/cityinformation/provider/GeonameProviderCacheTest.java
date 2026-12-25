package pl.city.cityinformation.provider;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.CacheManager;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import pl.city.cityinformation.client.GeonamesClient;
import pl.city.cityinformation.dto.Geoname.GeoNameCity;
import pl.city.cityinformation.dto.Geoname.GeonameDto;
import pl.city.cityinformation.exception.CityNotFoundException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
@ActiveProfiles("test")
class GeonameProviderCacheTest {
    private static final GeoNameCity WARSAW =
            new GeoNameCity("Warsaw", "PL", "Poland", "city", 1702139L, "52.22977", "21.01178");

    @MockitoBean
    private GeonamesClient client;
    @Autowired
    private GeonameProvider provider;
    @Autowired
    private CacheManager cacheManager;

    @BeforeEach
    void clearCache() {
        cacheManager.getCache("cities").clear();
    }

    @Test
    void asksGeoNamesOnceForTheSameCity() {
        when(client.getCity(any(), anyInt(), anyInt(), any())).thenReturn(new GeonameDto(1, List.of(WARSAW)));

        assertEquals(WARSAW, provider.getCityByName("Warszawa"));
        assertEquals(WARSAW, provider.getCityByName(" warszawa "));

        verify(client, times(1)).getCity(any(), anyInt(), anyInt(), any());
    }

    @Test
    void doesNotCacheMissingCity() {
        when(client.getCity(any(), anyInt(), anyInt(), any())).thenReturn(new GeonameDto(0, List.of()));

        assertThrows(CityNotFoundException.class, () -> provider.getCityByName("Brak"));
        assertThrows(CityNotFoundException.class, () -> provider.getCityByName("Brak"));

        verify(client, times(2)).getCity(any(), anyInt(), anyInt(), any());
    }
}