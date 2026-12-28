package com.openclassrooms.mddapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Post details included in a feed item")
public class PostSummary {

    @Schema(description = "Post identifier", example = "42")
    private Long id;

    @Schema(description = "Post title", example = "A beginner's guide to yoga")
    private String title;

    @Schema(description = "Post content", example = "Here are a few tips to get started...")
    private String content;

    @Schema(description = "Post author")
    private AuthorResponse author;

    @Schema(description = "Post creation date and time", example = "2026-12-28T14:30:00")
    private LocalDateTime createdAt;
}
