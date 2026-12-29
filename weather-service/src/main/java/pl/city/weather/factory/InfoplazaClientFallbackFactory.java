package pl.city.weather.factory;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import pl.city.common.exception.CityAggregatorException;
import pl.city.weather.client.InfoplazaClient;

@Component
@Slf4j
public class InfoplazaClientFallbackFactory implements FallbackFactory<InfoplazaClient> {
    @Override
    public InfoplazaClient create(Throwable cause) {
        return (lat, lon, apiKey) -> {
            log.error("[Fallback] Infoplaza request failed: {}", cause.getClass().getSimpleName());
            throw new CityAggregatorException(HttpStatus.SERVICE_UNAVAILABLE, "Infoplaza API is not available");
        };
    }
}
