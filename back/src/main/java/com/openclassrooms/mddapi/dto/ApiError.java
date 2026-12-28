package com.openclassrooms.mddapi.dto;

import java.time.Instant;
import java.util.Map;

/** Structure commune des erreurs exposées par l'API. */
public record ApiError(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> validationErrors
) {
}
