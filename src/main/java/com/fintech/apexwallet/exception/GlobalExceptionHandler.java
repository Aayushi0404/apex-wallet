package com.fintech.apexwallet.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Ye function saare "RuntimeException" ko pakdega
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(RuntimeException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        
        // Error message ko clean format me JSON me daal rahe hain
        errorResponse.put("error", ex.getMessage());
        errorResponse.put("status", "FAILED");
        
        return ResponseEntity.badRequest().body(errorResponse);
    }
}