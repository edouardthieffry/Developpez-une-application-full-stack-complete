package com.openclassrooms.mddapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Information required to create an account")
public class RegisterRequest {

    @NotBlank
    @Schema(description = "Display name for the new account", example = "Alex", minLength = 1, requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @NotBlank
    @Email
    @Schema(description = "Email address for the new account", example = "alex@example.com", format = "email", requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @NotBlank
    @Schema(description = "Plain-text password supplied over HTTPS; the server stores only its BCrypt hash", example = "secret123", format = "password", minLength = 1, requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;
}

