package com.openclassrooms.mddapi.dto;

import com.openclassrooms.mddapi.models.User;

import java.time.LocalDateTime;

public record UserResponse(
  Integer id,
  String username,
  String email,
  LocalDateTime createdAt,
  LocalDateTime updatedAt) {

  public static UserResponse from(User user) {
    return new UserResponse(
      user.getId(),
      user.getUsername(),
      user.getEmail(),
      user.getCreatedAt(),
      user.getUpdatedAt());
  }
}
