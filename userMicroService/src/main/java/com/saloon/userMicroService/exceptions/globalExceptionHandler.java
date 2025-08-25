package com.saloon.userMicroService.exceptions;


import com.saloon.userMicroService.payload.response.ExceptionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class globalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse>ExceptionHandler(Exception ex, WebRequest weq)
    {
        ExceptionResponse response = new ExceptionResponse(
                ex.getMessage(),
                weq.getDescription(false),
        LocalDateTime.now());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
