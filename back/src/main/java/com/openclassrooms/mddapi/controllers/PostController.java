package com.openclassrooms.mddapi.controllers;

import com.openclassrooms.mddapi.dto.CommentRequest;
import com.openclassrooms.mddapi.dto.CommentResponse;
import com.openclassrooms.mddapi.dto.PostRequest;
import com.openclassrooms.mddapi.dto.PostResponse;
import com.openclassrooms.mddapi.services.PostService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/post")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    /**
     * Récupère un article à partir de son identifiant.
     *
     * @param id identifiant de l'article
     * @return l'article correspondant
     */
    @GetMapping("/{id}")
    public ResponseEntity<PostResponse> getPostById(@PathVariable Integer id) {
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
    public ResponseEntity<PostResponse> createPost(@RequestBody PostRequest postRequest) {
        PostResponse post = postService.createPost(postRequest);
        return ResponseEntity.ok(post);
    }

    @PostMapping("/{id}/comments")
    public ResponseEntity<CommentResponse> addCommentToPost(
            @PathVariable Integer id,
            @RequestBody CommentRequest commentRequest
    ) {
        CommentResponse comment = postService.addCommentToPost(id, commentRequest);
        return ResponseEntity.ok(comment);
    }
}
