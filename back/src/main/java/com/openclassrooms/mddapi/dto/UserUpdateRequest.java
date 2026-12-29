package com.openclassrooms.mddapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;


@Data
@Schema(description = "Profile fields to update; omitted or blank fields are left unchanged")
public class UserUpdateRequest {

    @Size(max = 50)
    @Schema(description = "New display name", example = "Alex")
    private String username;

    @Email
    @Size(max = 254)
    @Schema(description = "New email address", example = "alex@example.com")
    private String email;

    @Pattern(regexp = "(?s)^\\s*$|^.{8,72}$", message = "Le mot de passe doit contenir entre 8 et 72 caractères.")
    @Schema(description = "New password", example = "newSecret123")
    private String password;
}
