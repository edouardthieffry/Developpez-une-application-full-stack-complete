package com.openclassrooms.mddapi.dto;

import lombok.Data;

@Data
public class PostRequest {
    private String title;
    private String content;
    private Long subjectId;
}