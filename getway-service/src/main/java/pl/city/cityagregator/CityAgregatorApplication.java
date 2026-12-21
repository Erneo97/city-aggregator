package pl.city.cityagregator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "pl.city")
public class CityAgregatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(CityAgregatorApplication.class, args);
    }

}
