package com.openclassrooms.mddapi.controllers;

import com.openclassrooms.mddapi.dto.CommentRequest;
import com.openclassrooms.mddapi.dto.CommentResponse;
import com.openclassrooms.mddapi.dto.PostRequest;
import com.openclassrooms.mddapi.dto.PostResponse;
import com.openclassrooms.mddapi.services.PostService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@Tag(name = "Posts", description = "Read and create posts and add comments")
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
            @ApiResponse(responseCode = "200", description = "Post returned"),
            @ApiResponse(responseCode = "404", description = "Post not found")
    })
    public ResponseEntity<PostResponse> getPostById(@PathVariable Long id) {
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
            @ApiResponse(responseCode = "200", description = "Post created"),
            @ApiResponse(responseCode = "400", description = "Request validation failed"),
            @ApiResponse(responseCode = "401", description = "Authentication is required"),
            @ApiResponse(responseCode = "404", description = "Authenticated user or subject not found")
    })
    public ResponseEntity<PostResponse> createPost(@Valid @RequestBody PostRequest postRequest) {
        PostResponse post = postService.createPost(postRequest);
        return ResponseEntity.ok(post);
    }

    @PostMapping("/{id}/comments")
    @Operation(summary = "Add a comment", description = "Adds a comment to the specified post as the authenticated user.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Comment created"),
            @ApiResponse(responseCode = "400", description = "Request validation failed"),
            @ApiResponse(responseCode = "401", description = "Authentication is required"),
            @ApiResponse(responseCode = "404", description = "Post not found")
    })
    public ResponseEntity<CommentResponse> addCommentToPost(
            @PathVariable Long id,
            @Valid @RequestBody CommentRequest commentRequest
    ) {
        CommentResponse comment = postService.addCommentToPost(id, commentRequest);
        return ResponseEntity.ok(comment);
    }
}
