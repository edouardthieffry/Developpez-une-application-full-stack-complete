package com.openclassrooms.mddapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@Schema(description = "Post details returned by the API")
public class PostResponse {
    @Schema(description = "Post identifier", example = "42")
    private Long id;

    @Schema(description = "Post title", example = "A beginner's guide to yoga")
    private String title;

    @Schema(description = "Post content", example = "Here are a few tips to get started...")
    private String content;

    @Schema(description = "Name of the post author", example = "Alex")
    private String authorName;

    @Schema(description = "Title of the post subject", example = "Yoga")
    private String topicTitle;

    @Schema(description = "Post creation date and time", example = "2026-12-28T14:30:00")
    private LocalDateTime createdAt;
}
