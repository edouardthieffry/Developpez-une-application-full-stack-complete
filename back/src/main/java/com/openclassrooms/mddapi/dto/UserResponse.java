package com.openclassrooms.mddapi.dto;

import com.openclassrooms.mddapi.models.User;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponse{
  private String username;
  private String email;
}
