package com.example.mascotas2.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

  @ExceptionHandler(RuntimeException.class)
  public ResponseEntity<?> handleRuntime(RuntimeException ex) {
    return ResponseEntity.badRequest().body(Map.of(
      "timestamp", Instant.now().toString(),
      "error", ex.getClass().getSimpleName(),
      "message", ex.getMessage()
    ));
  }
}

