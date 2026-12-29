package com.openclassrooms.mddapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Credentials used to authenticate an existing account")
public class LoginRequest {

    @NotBlank
    @Email
    @Schema(description = "Account email address", example = "alex@example.com", format = "email", requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @NotBlank
    @Schema(description = "Account password", example = "secret123", format = "password", requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;
}
