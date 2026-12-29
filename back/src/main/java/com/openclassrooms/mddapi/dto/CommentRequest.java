package com.openclassrooms.mddapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Information required to add a comment")
public class CommentRequest {
    @Schema(description = "Comment text", example = "Thanks for sharing these tips!")
    private String content;
}
