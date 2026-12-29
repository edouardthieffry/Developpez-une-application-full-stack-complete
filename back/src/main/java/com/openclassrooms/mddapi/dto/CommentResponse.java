package com.openclassrooms.mddapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@Schema(description = "Comment details returned by the API")
public class CommentResponse {
    @Schema(description = "Comment identifier", example = "18")
    private Long id;

    @Schema(description = "Name of the comment author", example = "Alex")
    private String authorName;

    @Schema(description = "Comment text", example = "Thanks for sharing these tips!")
    private String content;

    @Schema(description = "Comment creation date and time", example = "2026-12-28T14:30:00")
    private LocalDateTime createdAt;
}
