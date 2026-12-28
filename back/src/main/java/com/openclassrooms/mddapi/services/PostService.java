package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.dto.CommentResponse;
import com.openclassrooms.mddapi.dto.PostRequest;
import com.openclassrooms.mddapi.dto.PostResponse;
import com.openclassrooms.mddapi.models.Post;
import com.openclassrooms.mddapi.exceptions.ResourceNotFoundException;
import com.openclassrooms.mddapi.mappers.PostMapper;
import com.openclassrooms.mddapi.repository.PostRepository;
import com.openclassrooms.mddapi.repository.SubjectRepository;
import com.openclassrooms.mddapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final PostMapper postMapper;
    private final SubjectRepository subjectRepository;
    private final UserRepository userRepository;

    public PostResponse createPost(PostRequest postRequest){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        var author = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur authentifié introuvable."));
        var subject = subjectRepository.findById(Math.toIntExact(postRequest.getTopicId()))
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

    public PostResponse getPostById(Integer id){
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post introuvable."));
        return postMapper.toResponse(post);
    }

    public List<CommentResponse> getCommentsByPost(Integer id) {
        return null;
    }
}
