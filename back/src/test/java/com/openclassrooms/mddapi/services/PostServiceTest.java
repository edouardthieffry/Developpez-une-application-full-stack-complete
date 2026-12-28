package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.dto.PostResponse;
import com.openclassrooms.mddapi.models.Post;
import com.openclassrooms.mddapi.repository.PostRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.data.domain.Sort;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PostServiceTest {
    @Mock
    private PostRepository postRepository;

    @InjectMocks
    private PostService postService;

    @Test
    void shouldReturnAllPostsSortedByCreatedAtInRequestedDirection() {
        Post post = new Post();
        List<Post> expected = List.of(post);
        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        when(postRepository.findAll(sort)).thenReturn(expected);

        List<PostResponse> actual = postService.getAllPosts(Sort.Direction.DESC);

        Assertions.assertEquals(expected, actual);
        verify(postRepository).findAll(sort);
    }

    @Test
    void shouldReturnPostWhenIdExists() {
        Post expected = new Post();
        when(postRepository.findById(1)).thenReturn(Optional.of(expected));

        PostResponse actual = postService.getPostById(1);

        Assertions.assertSame(expected, actual);
        verify(postRepository).findById(1);
    }

    @Test
    void shouldThrowExceptionWhenPostIdDoesNotExist() {
        when(postRepository.findById(1)).thenReturn(Optional.empty());

        Assertions.assertThrows(RuntimeException.class, () -> postService.getPostById(1));
        verify(postRepository).findById(1);
    }
}
