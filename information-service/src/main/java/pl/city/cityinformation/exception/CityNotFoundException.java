package pl.city.cityinformation.exception;

import org.springframework.http.HttpStatus;

public class CityNotFoundException extends CityInformationException {
    public CityNotFoundException(String city) {
        super(HttpStatus.NOT_FOUND, String.format("City '%s' not found", city));
    }
}
