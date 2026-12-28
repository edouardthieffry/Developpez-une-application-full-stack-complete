package com.openclassrooms.mddapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Information required to create an account")
public class RegisterRequest {

    @NotBlank
    @Schema(description = "Display name for the new account", example = "Alex", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @NotBlank
    @Email
    @Schema(description = "Email address for the new account", example = "alex@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @NotBlank
    @Schema(description = "Password for the new account", example = "secret123", requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;
}

