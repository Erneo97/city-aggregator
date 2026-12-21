package pl.city.cityinformation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "pl.city")
public class CityInformationApplication {

    public static void main(String[] args) {
        SpringApplication.run(CityInformationApplication.class, args);
    }

}
