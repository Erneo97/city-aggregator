package pl.city.cityagregator.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class CityAggregatorException extends RuntimeException {
    private final HttpStatus status;

    public CityAggregatorException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }
}