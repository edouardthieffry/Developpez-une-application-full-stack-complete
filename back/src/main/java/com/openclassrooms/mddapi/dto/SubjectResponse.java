package com.openclassrooms.mddapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Subject details")
public class SubjectResponse {

    @Schema(description = "Subject identifier", example = "3")
    private Integer id;

    @Schema(description = "Subject name", example = "Yoga")
    private String name;

    @Schema(description = "Subject description", example = "Practices and advice for yoga")
    private String description;
}
