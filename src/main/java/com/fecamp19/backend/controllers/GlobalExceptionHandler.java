package com.fecamp19.backend.controllers;

import com.fecamp19.backend.exceptions.FileUploadException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import software.amazon.awssdk.core.exception.ApiCallTimeoutException;
import software.amazon.awssdk.core.exception.ApiCallAttemptTimeoutException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.converter.HttpMessageNotReadableException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    /* For Validation @Valid not valid
    HTTP STATUS CODE: 400
    {
      "email": "must be a well-formed email address",
      "username": "must not be blank"
    } */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        Map<String,String> fieldErrors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            fieldErrors.put(fieldName, errorMessage);
        });

        Map<String, Object> body = new HashMap<>();
        body.put("status", "error");
        body.put("message", fieldErrors);
        return ResponseEntity.badRequest().body(body);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", "error");
        body.put("message", "ENUM not match");
        body.put("timestamp", java.time.Instant.now().toString());

        return ResponseEntity.badRequest().body(body);
    }

    /* Database Violation
    HTTP STATUS CODE: 400
    {
        "message": "could not execute statement; SQL [n/a]; constraint [users.username_unique]; nested exception is org.hibernate.exception.ConstraintViolationException..."
    } */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String,String>> handleDataIntegrityViolationException(DataIntegrityViolationException ex) {
        Map<String,String> errors = new HashMap<>();
        errors.put("status", "error");
        errors.put("message", ex.getMessage());
        return ResponseEntity.badRequest().body(errors);
    }

    /* From throw new ResponseStatusException(...)
    HTTP STATUS CODE: 404 <-- ex.getStatusCode()
    { "message": "User with ID 10 not found" } <-- ex.getReason()
     */
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String,String>> handleResponseStatusException(ResponseStatusException ex) {
        Map<String,String> body = new HashMap<>();
        body.put("status", "error");
        body.put("message", ex.getReason());
        return ResponseEntity.status(ex.getStatusCode()).body(body);
    }

    // Authentication Fail
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<Map<String, Object>> handleAuthenticationException(AuthenticationException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", "error");
        body.put("message", ex.getMessage());
        body.put("timestamp", java.time.Instant.now().toString());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(body);
    }

    // File upload failed
    @ExceptionHandler(FileUploadException.class)
    public ResponseEntity<Map<String, Object>> handleFileUploadException(FileUploadException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", "error");
        body.put("message", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(body);
    }

    // DB connection pool exhausted (Hikari timeout) or other data access failure
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Map<String, Object>> handleDataAccessException(DataAccessException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", "error");
        body.put("message", "Service temporarily unavailable, please retry");
        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(body);
    }

    // S3 API call exceeded the configured timeout
    @ExceptionHandler({ApiCallTimeoutException.class, ApiCallAttemptTimeoutException.class})
    public ResponseEntity<Map<String, Object>> handleAwsTimeout(RuntimeException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", "error");
        body.put("message", "Storage operation timed out, please retry");
        return ResponseEntity
                .status(HttpStatus.GATEWAY_TIMEOUT)
                .body(body);
    }

}
