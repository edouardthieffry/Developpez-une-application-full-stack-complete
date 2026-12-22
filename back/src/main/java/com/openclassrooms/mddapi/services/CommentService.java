package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.models.Comment;
import com.openclassrooms.mddapi.repository.CommentRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Data
@Service
public class CommentService {
    @Autowired
    private final CommentRepository commentRepository;

    public List<Comment> getCommentByPostId(Integer id){
        return commentRepository.findAllByPostId(id);
    }

    public Comment createComment(Comment comment){
        return commentRepository.save(comment);
    }
}
