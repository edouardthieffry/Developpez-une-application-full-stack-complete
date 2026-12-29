package com.openclassrooms.mddapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;


@Data
@Schema(description = "Profile fields to update; omitted or blank fields are left unchanged")
public class UserUpdateRequest {

    @Schema(description = "New display name", example = "Alex")
    private String username;

    @Schema(description = "New email address", example = "alex@example.com")
    private String email;

    @Schema(description = "New password", example = "newSecret123")
    private String password;
}
