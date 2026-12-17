package pl.city.cityaggregator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "pl.city")
public class CityAggregatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(CityAggregatorApplication.class, args);
    }

}
