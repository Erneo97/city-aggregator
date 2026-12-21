package pl.city.weather.client;

import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

public class InfoplazaFeignConfig {
    @Bean
    public RequestInterceptor infoplazaApiKeyInterceptor(
            @Value("${infoplaza.api.key}") String apiKey) {
        return template -> template.header("X-API-Key", apiKey);
    }
}
