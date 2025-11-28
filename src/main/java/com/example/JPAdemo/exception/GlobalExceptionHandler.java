package com.example.JPAdemo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler({NotFound.class})
    public ResponseEntity<Map<String, Object>> exceptionHandler(Exception e){
        Map<String, Object> m = new HashMap<>();
        m.put("Status Code", HttpStatus.NOT_FOUND.value());
        m.put("Error", "NOT_FOUND");
        m.put("message", e.getMessage());

        return new ResponseEntity<>(m, HttpStatus.NOT_FOUND);
    }
}
