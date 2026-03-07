package com.springbootweb.mvc.advices;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> handleResourceNotFoundException(NoSuchElementException exception){
        return new ResponseEntity<>("Resource not found", HttpStatus.NOT_FOUND);
    }
    //here we r only returning a string but ideally we should return an object containing much more info



}
