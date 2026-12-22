package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.models.Post;
import com.openclassrooms.mddapi.models.User;
import com.openclassrooms.mddapi.repository.CommentRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import static org.mockito.Mockito.when;
import com.openclassrooms.mddapi.models.Comment;

@ExtendWith(MockitoExtension.class)
public class CommentServiceTest {
    @Mock
    private CommentRepository commentRepository;

    @InjectMocks
    private CommentService commentService;

    @Test
    void ShouldReturnListOfCommentsByPostID() {
        Comment comment = new Comment();
        List<Comment> expected = List.of(comment);

        when(commentRepository.findAllByPostId(1)).thenReturn(expected);

        List<Comment> actual = commentService.getCommentByPostId(1);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void ShouldReturnEmptyListWhenPostHasNoComments(){
        when(commentRepository.findAllByPostId(1)).thenReturn(List.of());

        Assertions.assertTrue(commentService.getCommentByPostId(1).isEmpty());
    }

    @Test
    void shouldCreateCommentSuccessfully(){
        Comment comment = new Comment();
        comment.setId(1);
        comment.setContent("content");
        comment.setAuthor(new User());
        comment.setPost(new Post());
        comment.setCreatedAt(LocalDateTime.now());

        when(commentRepository.save(comment)).thenReturn(comment);

        Comment result = commentService.createComment(comment);

        Assertions.assertEquals(1,result.getId());
        Assertions.assertSame(comment, result);
    }
}
