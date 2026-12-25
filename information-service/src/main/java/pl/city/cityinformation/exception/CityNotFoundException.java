package pl.city.cityinformation.exception;

import org.springframework.http.HttpStatus;
import pl.city.common.exception.CityAggregatorException;

public class CityNotFoundException extends CityAggregatorException {
    public CityNotFoundException(String city) {
        super(HttpStatus.NOT_FOUND, String.format("City '%s' not found", city));
    }
}
