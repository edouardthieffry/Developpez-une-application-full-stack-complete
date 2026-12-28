package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.models.Post;
import com.openclassrooms.mddapi.exceptions.ResourceNotFoundException;
import com.openclassrooms.mddapi.repository.PostRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Data
@Service
public class PostService {
    @Autowired
    private final PostRepository postRepository;

    public Post createPost(Post post){
        return postRepository.save(post);
    }

    public List<Post> getAllPosts(Sort.Direction direction) {
        Sort sort = Sort.by(direction, "createdAt");
        return postRepository.findAll(sort);
    }

    public Post getPostById(Integer id){
        return postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post introuvable."));
    }
}
