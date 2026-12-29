package com.openclassrooms.mddapi.controllers;

import com.openclassrooms.mddapi.dto.CommentRequest;
import com.openclassrooms.mddapi.dto.CommentResponse;
import com.openclassrooms.mddapi.dto.PostRequest;
import com.openclassrooms.mddapi.dto.PostResponse;
import com.openclassrooms.mddapi.dto.ApiError;
import com.openclassrooms.mddapi.services.PostService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@Tag(name = "Posts", description = "Read and create posts and add comments")
@SecurityRequirement(name = "bearerAuth")
public class PostController {

    private final PostService postService;

    /**
     * Récupère un article à partir de son identifiant.
     *
     * @param id identifiant de l'article
     * @return l'article correspondant
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get a post", description = "Returns a post by its identifier.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Post returned", content = @Content(schema = @Schema(implementation = PostResponse.class))),
            @ApiResponse(responseCode = "401", description = "Missing or invalid bearer token", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "Post not found", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected server error", content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<PostResponse> getPostById(@Parameter(description = "Post identifier", example = "42", required = true) @PathVariable Long id) {
        PostResponse post = postService.getPostById(id);
        return ResponseEntity.ok(post);
    }

    /**
     * Crée un nouvel article.
     *
     * @param postRequest données de l'article à créer
     * @return l'article créé
     */
    @PostMapping
    @Operation(summary = "Create a post", description = "Creates a post for the authenticated user.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Post created", content = @Content(schema = @Schema(implementation = PostResponse.class))),
            @ApiResponse(responseCode = "400", description = "Request body is invalid", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "401", description = "Missing or invalid bearer token", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "Authenticated user or subject not found", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected server error", content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<PostResponse> createPost(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Post title, content and subject identifier", required = true, content = @Content(schema = @Schema(implementation = PostRequest.class)))
            @Valid @RequestBody PostRequest postRequest) {
        PostResponse post = postService.createPost(postRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(post);
    }

    @PostMapping("/{id}/comments")
    @Operation(summary = "Add a comment", description = "Adds a comment to the specified post as the authenticated user.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Comment created", content = @Content(schema = @Schema(implementation = CommentResponse.class))),
            @ApiResponse(responseCode = "400", description = "Request body is invalid", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "401", description = "Missing or invalid bearer token", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "Post not found", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected server error", content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<CommentResponse> addCommentToPost(
            @Parameter(description = "Post identifier", example = "42", required = true) @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Comment text", required = true, content = @Content(schema = @Schema(implementation = CommentRequest.class)))
            @Valid @RequestBody CommentRequest commentRequest
    ) {
        CommentResponse comment = postService.addCommentToPost(id, commentRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(comment);
    }
}
