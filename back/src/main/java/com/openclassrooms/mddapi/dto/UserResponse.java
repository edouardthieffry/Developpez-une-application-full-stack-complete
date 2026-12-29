package com.openclassrooms.mddapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Public profile details for a user")
public class UserResponse{
  @Schema(description = "User's display name", example = "Alex")
  private String username;

  @Schema(description = "User's email address", example = "alex@example.com")
  private String email;
}
