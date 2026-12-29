package com.openclassrooms.mddapi.controllers;

import com.openclassrooms.mddapi.dto.FeedItemResponse;
import com.openclassrooms.mddapi.dto.ApiError;
import com.openclassrooms.mddapi.services.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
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
@SecurityRequirement(name = "bearerAuth")
public class FeedController {

    private final PostService postService;

    @GetMapping
    @Operation(summary = "Get the personalized feed", description = "Returns posts from the authenticated user's subscribed subjects, sorted by creation date.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Feed returned; an empty list is returned when the user has no subscriptions", content = @Content(array = @ArraySchema(schema = @Schema(implementation = FeedItemResponse.class)), examples = @ExampleObject(value = "[{\"post\":{\"id\":42,\"title\":\"A beginner's guide to yoga\",\"content\":\"A few tips to get started.\",\"author\":{\"id\":12,\"username\":\"Alex\"},\"createdAt\":\"2026-12-29T14:30:00\"},\"subject\":{\"id\":3,\"name\":\"Yoga\",\"description\":\"Practices and advice for yoga\"}}]"))),
            @ApiResponse(responseCode = "401", description = "Missing or invalid bearer token", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected server error", content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<List<FeedItemResponse>> getFeed(
            @Parameter(description = "Sort direction by post creation date; values other than 'asc' use descending order", example = "desc", schema = @Schema(allowableValues = {"asc", "desc"}))
            @RequestParam(defaultValue = "desc") String sort
    ) {
        Sort.Direction direction = "asc".equalsIgnoreCase(sort) ? Sort.Direction.ASC : Sort.Direction.DESC;
        return ResponseEntity.ok(postService.getFeed(direction));
    }
}
