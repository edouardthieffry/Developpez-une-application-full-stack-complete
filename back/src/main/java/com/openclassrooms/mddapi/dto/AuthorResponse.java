package com.openclassrooms.mddapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Public author details")
public class AuthorResponse{

    @Schema(description = "Author identifier", example = "12")
    private Long id;

    @Schema(description = "Author username", example = "alex")
    private String username;
}
