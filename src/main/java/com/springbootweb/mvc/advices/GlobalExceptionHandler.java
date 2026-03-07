package com.springbootweb.mvc.advices;

import com.springbootweb.mvc.exceptions.ResourceNotFOundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {

//    @ExceptionHandler(NoSuchElementException.class)
//    public ResponseEntity<ApiError> handleResourceNotFoundException(NoSuchElementException exception){
//        ApiError apiError=ApiError.builder().status(HttpStatus.NOT_FOUND).msg("Resource not found")
//                .build();
//        return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);
//    }

    @ExceptionHandler(ResourceNotFOundException.class)
    public ResponseEntity<ApiError> handleResourceNotFoundException(ResourceNotFOundException exception){
        ApiError apiError=ApiError.builder().status(HttpStatus.NOT_FOUND).msg("Resource not found")
                .build();
        return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);
    }


}
