package pl.city.cityinformation.factory;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import pl.city.cityinformation.client.GeonamesClient;
import pl.city.common.exception.CityAggregatorException;

@Component
@Slf4j
public class GeonamesClientFallbackFactory implements FallbackFactory<GeonamesClient> {
    @Override
    public GeonamesClient create(Throwable cause) {
        return (name, fuzzy, maxRow, userName) -> {
            log.error("[Fallback] GeoNames request failed: {}", cause.getClass().getSimpleName());
            throw new CityAggregatorException(HttpStatus.SERVICE_UNAVAILABLE, "GeoNames API is not available");
        };
    }
}
