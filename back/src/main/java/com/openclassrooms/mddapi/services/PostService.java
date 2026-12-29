package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.dto.*;
import com.openclassrooms.mddapi.models.Comment;
import com.openclassrooms.mddapi.models.Post;
import com.openclassrooms.mddapi.exceptions.ResourceNotFoundException;
import com.openclassrooms.mddapi.mappers.PostMapper;
import com.openclassrooms.mddapi.models.Subject;
import com.openclassrooms.mddapi.models.User;
import com.openclassrooms.mddapi.repository.CommentRepository;
import com.openclassrooms.mddapi.repository.PostRepository;
import com.openclassrooms.mddapi.repository.SubjectRepository;
import com.openclassrooms.mddapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostService {
    private final PostRepository postRepository;
    private final PostMapper postMapper;
    private final SubjectRepository subjectRepository;
    private final UserRepository userRepository;
    private final UserService userService;
    private final CommentRepository commentRepository;

    /** Creates a post for the authenticated user and the selected subject. */
    @Transactional
    public PostResponse createPost(PostRequest postRequest){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        var author = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur authentifié introuvable."));
        var subject = subjectRepository.findById(postRequest.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Sujet introuvable."));

        Post post = postMapper.toEntity(postRequest, author, subject);
        return postMapper.toResponse(postRepository.save(post));
    }

    public List<PostResponse> getAllPosts(Sort.Direction direction) {
        Sort sort = Sort.by(direction, "createdAt");
        return postRepository.findAll(sort).stream()
                .map(postMapper::toResponse)
                .collect(Collectors.toList());
    }

    /** Loads a post by its identifier. */
    public PostResponse getPostById(Integer id){
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post introuvable."));
        return postMapper.toResponse(post);
    }

    /** Adds a comment to an existing post as the authenticated user. */
    @Transactional
    public CommentResponse addCommentToPost(Integer postId, CommentRequest commentRequest){
        User user = userService.getAuthenticatedUser();
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));

        Comment comment = Comment.builder()
                .content(commentRequest.getContent())
                .post(post)
                .author(user)
                .build();

        Comment savedComment = commentRepository.save(comment);
        return postMapper.toCommentDto(savedComment);
    }

    /** Returns posts for the authenticated user's subscribed subjects in the requested order. */
    public List<FeedItemResponse> getFeed(Sort.Direction direction) {
        User user = userService.getAuthenticatedUser();
        List<Subject> subscriptions = user.getSubjects();
        if(subscriptions.isEmpty()) {
            return List.of();
        }
        Sort sort = Sort.by(direction, "createdAt");
        return postRepository.findBySubjectIn(subscriptions, sort).stream().map(postMapper::toFeedItem).collect(java.util.stream.Collectors.toList());
    }}
