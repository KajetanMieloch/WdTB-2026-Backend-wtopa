package pl.wsb.wtopa.runtime.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.wtopa.runtime.application.*;

/** Wspólna obsługa błędów: wyjątek z serwisu -> odpowiedź ProblemDetail. */
@RestControllerAdvice
public class ApiErrors {

    // błędy przy dodawaniu

    @ExceptionHandler(ResultAlreadyExistsException.class)
    public ProblemDetail alreadyExists(ResultAlreadyExistsException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(RelatedNotFoundException.class)
    public ProblemDetail relatedNotFound(RelatedNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    // brak wyniku

}
