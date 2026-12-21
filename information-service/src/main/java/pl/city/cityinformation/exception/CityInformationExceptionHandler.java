package pl.city.cityinformation.exception;

import feign.FeignException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class CityInformationExceptionHandler {
    @ExceptionHandler(CityInformationException.class)
    public ProblemDetail handleGlobal(CityInformationException exception) {
        log.warn("Error domain, status: {}, msg: {}", exception.getStatus(), exception.getMessage());
        return ProblemDetail.forStatusAndDetail(
                exception.getStatus(),
                exception.getMessage()
        );
    }

    @ExceptionHandler(FeignException.class)
    public ProblemDetail handleGithub(FeignException exception) {
        log.warn("Geo Name request failed; status: {}, msg: {}", exception.status(), exception.getMessage());
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_GATEWAY,
                String.format("Geo Name API request failed staus %d", exception.status())
        );
    }
}
