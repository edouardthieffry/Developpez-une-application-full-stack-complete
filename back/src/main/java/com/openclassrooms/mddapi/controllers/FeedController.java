package com.openclassrooms.mddapi.controllers;

import com.openclassrooms.mddapi.dto.FeedItemResponse;
import com.openclassrooms.mddapi.services.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/feed")
@RequiredArgsConstructor
@Tag(name = "Feed", description = "Posts from the subjects followed by the authenticated user")
public class FeedController {

    private final PostService postService;

    @GetMapping
    @Operation(summary = "Get the personalized feed", description = "Returns posts from the authenticated user's subscribed subjects, sorted by creation date.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Feed returned; an empty list is returned when the user has no subscriptions"),
            @ApiResponse(responseCode = "401", description = "Authentication is required")
    })
    public ResponseEntity<List<FeedItemResponse>> getFeed(
            @Parameter(description = "Sort direction by post creation date", example = "desc")
            @RequestParam(defaultValue = "desc") String sort
    ) {
        Sort.Direction direction = "asc".equalsIgnoreCase(sort) ? Sort.Direction.ASC : Sort.Direction.DESC;
        return ResponseEntity.ok(postService.getFeed(direction));
    }
}
