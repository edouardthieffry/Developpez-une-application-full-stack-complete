package com.openclassrooms.mddapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Information required to create a post")
public class PostRequest {
    @NotBlank
    @Size(max = 150)
    @Schema(description = "Post title; must not be blank", example = "A beginner's guide to yoga", minLength = 1, maxLength = 150, requiredMode = Schema.RequiredMode.REQUIRED)
    private String title;

    @NotBlank
    @Size(max = 10000)
    @Schema(description = "Post content; must not be blank", example = "Here are a few tips to get started...", minLength = 1, maxLength = 10000, requiredMode = Schema.RequiredMode.REQUIRED)
    private String content;

    @NotNull
    @Positive
    @Schema(description = "Positive identifier of the subject for the post", example = "3", minimum = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long subjectId;
}
