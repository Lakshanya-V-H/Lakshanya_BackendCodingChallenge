package com.hexaware.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(PlayerNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFound(PlayerNotFoundException e) {

        return new ResponseEntity<>("Employee not found with the given id", HttpStatus.NOT_FOUND);
    }
}
