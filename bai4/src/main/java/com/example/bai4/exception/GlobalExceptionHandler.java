package com.example.bai4.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<?> handleBusinessException(
            BusinessException ex
    ) {

        log.warn("Business Exception: {}", ex.getMessage());

        Map<String, Object> response = new HashMap<>();

        response.put("status", 400);
        response.put("errorCode", ex.getErrorCode());
        response.put("message", ex.getMessage());

        return new ResponseEntity<>(
                response,
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationException(
            MethodArgumentNotValidException ex
    ) {

        log.warn("Validation Exception");

        String message = ex
                .getBindingResult()
                .getFieldError()
                .getDefaultMessage();

        Map<String, Object> response = new HashMap<>();

        response.put("status", 400);
        response.put("errorCode", "VALIDATION_ERROR");
        response.put("message", message);

        return new ResponseEntity<>(
                response,
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(
            Exception ex
    ) {

        log.error("System Exception", ex);

        Map<String, Object> response = new HashMap<>();

        response.put("status", 500);
        response.put(
                "message",
                "Loi may chu noi bo. Vui long lien he quan tri vien"
        );

        return new ResponseEntity<>(
                response,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}