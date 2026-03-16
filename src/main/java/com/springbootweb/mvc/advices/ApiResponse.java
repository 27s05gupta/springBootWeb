package com.springbootweb.mvc.advices;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class ApiResponse<T> {

    private T data;
    private ApiError error;
    private LocalDateTime timeStamp;

    public ApiResponse(ApiError error) {
        this();
        this.error = error;
    }

    public ApiResponse(T data) {
        this();
        this.data = data;
    }

    public ApiResponse() {

        this.timeStamp=LocalDateTime.now();
    }
}
