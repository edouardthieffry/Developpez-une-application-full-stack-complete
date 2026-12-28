package com.openclassrooms.mddapi.dto;


import lombok.Builder;

@Builder
public record AuthResponse(String token) {
}