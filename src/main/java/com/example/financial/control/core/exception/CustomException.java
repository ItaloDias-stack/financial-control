package com.example.financial.control.core.exception;

import org.springframework.http.HttpStatus;

public class CustomException extends RuntimeException {
    private final HttpStatus status;

    public HttpStatus getHttpStatus(){
        return this.status;
    }

    public CustomException(String message, HttpStatus status) {
        super(message);
        this.status=status;
    }
}