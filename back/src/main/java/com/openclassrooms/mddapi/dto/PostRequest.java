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
    @Schema(description = "Post title", example = "A beginner's guide to yoga")
    private String title;

    @NotBlank
    @Size(max = 10000)
    @Schema(description = "Post content", example = "Here are a few tips to get started...")
    private String content;

    @NotNull
    @Positive
    @Schema(description = "Identifier of the subject for the post", example = "3")
    private Long subjectId;
}
