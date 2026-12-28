package com.openclassrooms.mddapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "A post and its subject, as shown in the personalized feed")
public class FeedItemResponse {

    @Schema(description = "Post summary")
    private PostSummary post;

    @Schema(description = "Subject the post belongs to")
    private SubjectResponse subject;
}
