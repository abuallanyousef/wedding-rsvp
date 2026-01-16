package com.yousef.wedding.app.web;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    // ----- 400: Bad Request (manual validation / bad inputs) -----
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> badRequest(IllegalArgumentException ex) {
        return error(HttpStatus.BAD_REQUEST, "BAD_REQUEST", ex.getMessage(), null);
    }

    // ----- 400: DTO validation errors (@Valid) -----
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> validation(MethodArgumentNotValidException ex) {

        Map<String, String> fields = new LinkedHashMap<>();
        for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
            // keep first error per field
            fields.putIfAbsent(fe.getField(), fe.getDefaultMessage());
        }

        Map<String, Object> details = new LinkedHashMap<>();
        details.put("fields", fields);

        return error(HttpStatus.BAD_REQUEST, "VALIDATION_ERROR",
                "Please check the highlighted fields and try again.", details);
    }

    // ----- 400: Malformed JSON / wrong types -----
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> badJson(HttpMessageNotReadableException ex) {
        return error(HttpStatus.BAD_REQUEST, "INVALID_JSON", "Invalid request body (JSON).", null);
    }

    // ----- 404 or 409: State issues (token not found / duplicates etc.) -----
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, Object>> stateError(IllegalStateException ex) {
        String msg = ex.getMessage() == null ? "" : ex.getMessage().toLowerCase();

        // 409 conflict for duplicates / already exists
        if (msg.contains("exists") || msg.contains("already")) {
            return error(HttpStatus.CONFLICT, "CONFLICT", ex.getMessage(), null);
        }

        // 404 for missing token etc.
        if (msg.contains("not found") || msg.contains("missing")) {
            return error(HttpStatus.NOT_FOUND, "NOT_FOUND", ex.getMessage(), null);
        }

        return error(HttpStatus.NOT_FOUND, "STATE_ERROR", ex.getMessage(), null);
    }

    // ----- 500: fallback -----
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> generic(Exception ex) {
        // Do not leak internal details to client
        return error(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_ERROR", "Internal server error", null);
    }

    // ----- helper -----
    private ResponseEntity<Map<String, Object>> error(
            HttpStatus status,
            String code,
            String message,
            Map<String, Object> details
    ) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("ok", false);
        body.put("code", code);
        body.put("message", message == null ? "" : message);
        if (details != null && !details.isEmpty()) {
            body.put("details", details);
        }
        return ResponseEntity.status(status).body(body);
    }
}
