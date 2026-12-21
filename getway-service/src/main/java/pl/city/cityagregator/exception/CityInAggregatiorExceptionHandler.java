package pl.city.cityagregator.exception;

import feign.FeignException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Slf4j
@ControllerAdvice
public class CityInAggregatiorExceptionHandler {
    @ExceptionHandler(CityAggregatorException.class)
    public ProblemDetail handleGlobal(CityAggregatorException exception) {
        log.warn("Error domain, status: {}, msg: {}", exception.getStatus(), exception.getMessage());
        return ProblemDetail.forStatusAndDetail(
                exception.getStatus(),
                exception.getMessage()
        );
    }

    @ExceptionHandler(FeignException.class)
    public ProblemDetail handleGithub(FeignException exception) {
        log.warn("Request failed; status: {}, msg: {}", exception.status(), exception.getMessage());
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_GATEWAY,
                String.format("Geo Name API request failed staus %d", exception.status())
        );
    }
}
