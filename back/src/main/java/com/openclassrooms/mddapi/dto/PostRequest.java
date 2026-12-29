package com.openclassrooms.mddapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Information required to create a post")
public class PostRequest {
    @Schema(description = "Post title", example = "A beginner's guide to yoga")
    private String title;

    @Schema(description = "Post content", example = "Here are a few tips to get started...")
    private String content;

    @Schema(description = "Identifier of the subject for the post", example = "3")
    private Long subjectId;
}
