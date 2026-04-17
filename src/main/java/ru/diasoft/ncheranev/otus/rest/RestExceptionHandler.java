package ru.diasoft.ncheranev.otus.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.diasoft.ncheranev.otus.exception.DuplicateException;
import ru.diasoft.ncheranev.otus.exception.NotFoundException;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(exception = {NotFoundException.class, DuplicateException.class})
    public ResponseEntity<String> handleNotFound(NotFoundException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}
