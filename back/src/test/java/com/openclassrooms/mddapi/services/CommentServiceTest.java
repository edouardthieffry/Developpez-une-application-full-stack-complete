package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.repository.CommentRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.verify;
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

        when(commentRepository.findAllByPostId(1L)).thenReturn(expected);

        List<Comment> actual = commentService.getCommentByPostId(1L);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void ShouldReturnEmptyListWhenPostHasNoComments(){
        when(commentRepository.findAllByPostId(1L)).thenReturn(List.of());

        Assertions.assertTrue(commentService.getCommentByPostId(1L).isEmpty());
    }

    @Test
    void shouldCreateCommentSuccessfully() {
        Comment comment = new Comment();
        Comment savedComment = new Comment();
        savedComment.setId(1L);

        when(commentRepository.save(comment)).thenReturn(savedComment);

        Comment result = commentService.createComment(comment);

        verify(commentRepository).save(comment);
        Assertions.assertSame(savedComment, result);
        Assertions.assertEquals(1, result.getId());
    }
}
