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
    @Schema(description = "New display name; omitted or blank values are ignored", example = "Alex", maxLength = 50)
    private String username;

    @Email
    @Size(max = 254)
    @Schema(description = "New email address; omitted or blank values are ignored", example = "alex@example.com", format = "email", maxLength = 254)
    private String email;

    @Pattern(regexp = "(?s)^\\s*$|^.{8,72}$", message = "Le mot de passe doit contenir entre 8 et 72 caractères.")
    @Schema(description = "New password; omitted or blank values are ignored, otherwise it must be 8 to 72 characters", example = "newSecret123", format = "password", maxLength = 72)
    private String password;
}
