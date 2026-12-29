package com.openclassrooms.mddapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Information required to add a comment")
public class CommentRequest {
    @NotBlank
    @Size(max = 2000)
    @Schema(description = "Comment text", example = "Thanks for sharing these tips!")
    private String content;
}
