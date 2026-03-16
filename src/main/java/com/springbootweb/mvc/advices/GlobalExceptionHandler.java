package com.springbootweb.mvc.advices;

import com.springbootweb.mvc.exceptions.ResourceNotFOundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

//    @ExceptionHandler(NoSuchElementException.class)
//    public ResponseEntity<ApiError> handleResourceNotFoundException(NoSuchElementException exception){
//        ApiError apiError=ApiError.builder().status(HttpStatus.NOT_FOUND).msg("Resource not found")
//                .build();
//        return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);
//    }

//    @ExceptionHandler(ResourceNotFOundException.class)
//    public ResponseEntity<ApiError> handleResourceNotFoundException(ResourceNotFOundException exception){
//        ApiError apiError=ApiError.builder()
//                .status(HttpStatus.NOT_FOUND)
//                .msg(exception.getMessage())
//                .build();
//        return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);
//    }


    @ExceptionHandler(ResourceNotFOundException.class)
    public ResponseEntity<ApiResponse<?>> handleResourceNotFoundException(ResourceNotFOundException exception){
        ApiError apiError=ApiError.builder()
                .status(HttpStatus.NOT_FOUND)
                .msg(exception.getMessage())
                .build();
        return errorHandler(apiError);
    }




    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleInternalServalError(Exception exception){
        ApiError apiError=ApiError.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .msg(exception.getMessage())
                .build();
        return errorHandler(apiError);
        //  return new ResponseEntity<>(apiError,HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleInputValidationExceptionErrors(MethodArgumentNotValidException exception){
        List<String> errors=exception.getBindingResult()
                .getAllErrors()
                .stream()
                .map(error->error.getDefaultMessage())
                .collect(Collectors.toList());

//        ApiError apiError=ApiError.builder()
//                .status(HttpStatus.BAD_REQUEST)
//                .msg(errors.toString())
//                .build();

        ApiError apiError=ApiError.builder()
                .status(HttpStatus.BAD_REQUEST)
                .msg("input validation false")
                .subErrros(errors)
                .build();

        return errorHandler(apiError);
//return new ResponseEntity<>(apiError,HttpStatus.BAD_REQUEST);
    }

    private ResponseEntity<ApiResponse<?>> errorHandler(ApiError apiError) {
        return new ResponseEntity<>(new ApiResponse<>(apiError),apiError.getStatus());
    }

}
