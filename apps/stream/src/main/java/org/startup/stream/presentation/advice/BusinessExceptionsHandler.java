package org.startup.stream.presentation.advice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.startup.stream.application.exception.ApplicationValidationException;
import org.startup.stream.domain.exception.DomainValidationException;
import org.startup.stream.domain.exception.StreamNotFoundException;
import org.startup.stream.domain.exception.StreamStatusTransitionException;

import java.util.Map;

@RestControllerAdvice
public class BusinessExceptionsHandler {
    private static final Logger log = LoggerFactory.getLogger(BusinessExceptionsHandler.class);

    @ExceptionHandler({DomainValidationException.class, ApplicationValidationException.class})
    public ResponseEntity<Map<String, String>> handleValidationException(RuntimeException e) {
        log.warn("[BusinessExceptionsHandler] Exception: {}, message: {}", e.getClass().getSimpleName(), e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("message", e.getMessage()));
    }

    @ExceptionHandler(StreamStatusTransitionException.class)
    public ResponseEntity<Map<String, String>> handleStatusTransitionException(StreamStatusTransitionException e) {
        log.warn("[BusinessExceptionsHandler] Exception: {}, message: {}", e.getClass().getSimpleName(), e.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("message", e.getMessage()));
    }

    @ExceptionHandler(StreamNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFoundException(StreamNotFoundException e) {
        log.warn("[BusinessExceptionsHandler] Exception: {}, message: {}", e.getClass().getSimpleName(), e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("message", e.getMessage()));
    }

    @ExceptionHandler({MethodArgumentTypeMismatchException.class, HttpMessageNotReadableException.class})
    public ResponseEntity<Map<String, String>> handleBadRequest(Exception e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "Malformed request"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleUnexpectedException(Exception e) {
        log.error("[BusinessExceptionsHandler] Unexpected exception", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("message", "Internal server error"));
    }
}
