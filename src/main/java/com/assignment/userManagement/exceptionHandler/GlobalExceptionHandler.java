package com.assignment.userManagement.exceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import reactor.core.publisher.Mono;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(CustomException.class)
    public Mono<String> handleCustomException(CustomException ex) {
        return Mono.just("Error: " + ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public Mono<String> handleException(Exception ex) {
        return Mono.just("Unexpected error occurred");
    }
}
