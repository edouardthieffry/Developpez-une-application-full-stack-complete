package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.dto.PostResponse;
import com.openclassrooms.mddapi.dto.FeedItemResponse;
import com.openclassrooms.mddapi.dto.CommentRequest;
import com.openclassrooms.mddapi.dto.CommentResponse;
import com.openclassrooms.mddapi.mappers.PostMapper;
import com.openclassrooms.mddapi.models.Comment;
import com.openclassrooms.mddapi.models.Post;
import com.openclassrooms.mddapi.models.User;
import com.openclassrooms.mddapi.models.Subject;
import com.openclassrooms.mddapi.repository.CommentRepository;
import com.openclassrooms.mddapi.repository.PostRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.data.domain.Sort;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.any;

@ExtendWith(MockitoExtension.class)
public class PostServiceTest {
    @Mock
    private PostRepository postRepository;

    @Mock
    private PostMapper postMapper;

    @Mock
    private UserService userService;

    @Mock
    private CommentRepository commentRepository;

    @InjectMocks
    private PostService postService;

    @Test
    void shouldReturnAllPostsSortedByCreatedAtInRequestedDirection() {
        Post post = new Post();
        List<Post> expected = List.of(post);
        PostResponse postResponse = PostResponse.builder().id(1L).build();
        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        when(postRepository.findAll(sort)).thenReturn(expected);
        when(postMapper.toResponse(post)).thenReturn(postResponse);

        List<PostResponse> actual = postService.getAllPosts(Sort.Direction.DESC);

        Assertions.assertEquals(List.of(postResponse), actual);
        verify(postRepository).findAll(sort);
    }

    @Test
    void shouldReturnPostWhenIdExists() {
        Post expected = new Post();
        PostResponse postResponse = PostResponse.builder().id(1L).build();
        when(postRepository.findById(1L)).thenReturn(Optional.of(expected));
        when(postMapper.toResponse(expected)).thenReturn(postResponse);

        PostResponse actual = postService.getPostById(1L);

        Assertions.assertSame(postResponse, actual);
        verify(postRepository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenPostIdDoesNotExist() {
        when(postRepository.findById(1L)).thenReturn(Optional.empty());

        Assertions.assertThrows(RuntimeException.class, () -> postService.getPostById(1L));
        verify(postRepository).findById(1L);
    }

    @Test
    void shouldAddCommentToPostAndReturnCommentResponse() {
        long postId = 1L;
        User user = new User();
        Post post = new Post();
        CommentRequest request = new CommentRequest();
        request.setContent("Un commentaire");
        CommentResponse expected = CommentResponse.builder().id(2L).content("Un commentaire").build();
        when(userService.getAuthenticatedUser()).thenReturn(user);
        when(postRepository.findById(postId)).thenReturn(Optional.of(post));
        when(commentRepository.save(any(Comment.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(postMapper.toCommentDto(any(Comment.class))).thenReturn(expected);

        CommentResponse actual = postService.addCommentToPost(postId, request);

        Assertions.assertSame(expected, actual);
        verify(commentRepository).save(any(Comment.class));
        verify(postMapper).toCommentDto(any(Comment.class));
    }

    @Test
    void shouldThrowNotFoundWhenAddingCommentToUnknownPost() {
        long postId = 1L;
        when(userService.getAuthenticatedUser()).thenReturn(new User());
        when(postRepository.findById(postId)).thenReturn(Optional.empty());

        ResponseStatusException exception = Assertions.assertThrows(
                ResponseStatusException.class,
                () -> postService.addCommentToPost(postId, new CommentRequest())
        );

        Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(commentRepository, org.mockito.Mockito.never()).save(any(Comment.class));
    }

    @Test
    void shouldReturnEmptyFeedWhenUserHasNoSubscriptions() {
        User user = new User();
        when(userService.getAuthenticatedUser()).thenReturn(user);

        List<FeedItemResponse> actual = postService.getFeed(Sort.Direction.DESC);

        Assertions.assertTrue(actual.isEmpty());
        verify(userService).getAuthenticatedUser();
        verify(postRepository, org.mockito.Mockito.never())
                .findBySubjectIn(any(), any(Sort.class));
    }

    @Test
    void shouldReturnFeedItemsForSubscribedSubjectsInRequestedOrder() {
        Subject subject = new Subject();
        User user = new User();
        user.setSubjects(List.of(subject));
        Post post = new Post();
        FeedItemResponse expected = new FeedItemResponse();
        Sort sort = Sort.by(Sort.Direction.ASC, "createdAt");
        when(userService.getAuthenticatedUser()).thenReturn(user);
        when(postRepository.findBySubjectIn(List.of(subject), sort)).thenReturn(List.of(post));
        when(postMapper.toFeedItem(post)).thenReturn(expected);

        List<FeedItemResponse> actual = postService.getFeed(Sort.Direction.ASC);

        Assertions.assertEquals(List.of(expected), actual);
        verify(postRepository).findBySubjectIn(List.of(subject), sort);
        verify(postMapper).toFeedItem(post);
    }
}
