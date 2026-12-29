package pl.city.cityinformation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Import;
import pl.city.common.exception.GlobalExceptionHandler;
import pl.city.common.feign.FeignConfig;

@SpringBootApplication
@EnableFeignClients(basePackages = "pl.city")
@Import({GlobalExceptionHandler.class, FeignConfig.class})
@EnableCaching
public class CityInformationApplication {

    public static void main(String[] args) {
        SpringApplication.run(CityInformationApplication.class, args);
    }
}
