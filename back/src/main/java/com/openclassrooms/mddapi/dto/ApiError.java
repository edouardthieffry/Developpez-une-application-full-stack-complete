package com.openclassrooms.mddapi.dto;

import java.time.Instant;
import java.util.Map;
import io.swagger.v3.oas.annotations.media.Schema;

/** Structure commune des erreurs exposées par l'API. */
@Schema(
        description = "Standard API error response",
        example = "{\"timestamp\":\"2026-12-29T18:30:00Z\",\"status\":400,\"error\":\"Bad Request\",\"message\":\"Les données fournies sont invalides.\",\"path\":\"/api/posts\",\"requestId\":\"ca3f0446-17cf-4cb0-9e2f-a71d8b333d45\",\"validationErrors\":{\"title\":\"must not be blank\"}}"
)
public record ApiError(
        @Schema(description = "UTC time when the error response was generated", example = "2026-12-29T18:30:00Z")
        Instant timestamp,
        @Schema(description = "HTTP status code", example = "400")
        int status,
        @Schema(description = "HTTP status phrase", example = "Bad Request")
        String error,
        @Schema(description = "Safe message intended for the API client", example = "Les données fournies sont invalides.")
        String message,
        @Schema(description = "Request path, without query parameters", example = "/api/posts")
        String path,
        @Schema(description = "Identifier for matching this response to the server log", example = "ca3f0446-17cf-4cb0-9e2f-a71d8b333d45")
        String requestId,
        @Schema(description = "Field-level validation messages; empty when the error is not a validation error")
        Map<String, String> validationErrors
) {
}
