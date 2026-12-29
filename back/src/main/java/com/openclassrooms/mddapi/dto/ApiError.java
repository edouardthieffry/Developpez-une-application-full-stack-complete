package com.openclassrooms.mddapi.dto;

import java.time.Instant;
import java.util.Map;
import io.swagger.v3.oas.annotations.media.Schema;

/** Structure commune des erreurs exposées par l'API. */
@Schema(description = "Standard API error response")
public record ApiError(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path,
        String requestId,
        Map<String, String> validationErrors
) {
}
