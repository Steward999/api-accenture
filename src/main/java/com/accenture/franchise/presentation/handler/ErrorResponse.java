package com.accenture.franchise.presentation.handler;

import java.time.Instant;
import java.util.List;

public record ErrorResponse(
        int status,
        String error,
        String message,
        Instant timestamp,
        List<FieldError> errors
) {
    public record FieldError(String field, String message) {}
}
