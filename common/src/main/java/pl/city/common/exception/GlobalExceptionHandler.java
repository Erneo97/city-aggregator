package pl.city.common.exception;

import feign.FeignException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(CityAggregatorException.class)
    public ProblemDetail handleGlobal(CityAggregatorException exception) {
        log.warn("Error domain, status: {}, msg: {}", exception.getStatus(), exception.getMessage());
        return ProblemDetail.forStatusAndDetail(
                exception.getStatus(),
                exception.getMessage()
        );
    }

    @ExceptionHandler(FeignException.class)
    public ProblemDetail handleFeign(FeignException exception) {
        log.warn("External API request failed; status: {}, msg: {}", exception.status(), exception.getMessage());
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_GATEWAY,
                String.format("External API request failed, status: %d", exception.status())
        );
    }
}
