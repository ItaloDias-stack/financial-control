package com.example.financial.control.core.service;

import com.example.financial.control.core.ResponseError.ResponseError;
import com.example.financial.control.core.exception.CustomException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionService {
    private static final Logger log = LoggerFactory.getLogger(JwtFilter.class);
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ResponseError> handleCustomException(CustomException exception){
        return ResponseEntity.status(exception.getHttpStatus()).body(new ResponseError(exception.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseError> handleGeneric(Exception exception){
        log.error("Unhandled exception", exception);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ResponseError(exception.getMessage()));
    }
}
