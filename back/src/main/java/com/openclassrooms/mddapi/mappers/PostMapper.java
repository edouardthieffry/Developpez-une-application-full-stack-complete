package com.openclassrooms.mddapi.mappers;

import com.openclassrooms.mddapi.dto.CommentResponse;
import com.openclassrooms.mddapi.dto.FeedItemResponse;
import com.openclassrooms.mddapi.dto.PostRequest;
import com.openclassrooms.mddapi.dto.PostResponse;
import com.openclassrooms.mddapi.models.Comment;
import com.openclassrooms.mddapi.models.Post;
import com.openclassrooms.mddapi.models.Subject;
import com.openclassrooms.mddapi.models.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PostMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(source = "request.title", target = "title")
    @Mapping(source = "request.content", target = "content")
    @Mapping(source = "author", target = "author")
    @Mapping(source = "subject", target = "subject")
    Post toEntity(PostRequest request, User author, Subject subject);

    @Mapping(source = "author.username", target = "authorName")
    @Mapping(source = "subject.name", target = "topicTitle")
    PostResponse toResponse(Post post);

    @Mapping(source = "author.username", target = "authorName")
    CommentResponse toCommentDto(Comment comment);

    @Mapping(target = "post.id", source = "id")
    @Mapping(target = "post.title", source = "title")
    @Mapping(target = "post.content", source = "content")
    @Mapping(target = "post.author", source = "author")
    @Mapping(target = "post.createdAt", source = "createdAt")
    @Mapping(target = "subject", source = "subject")
    FeedItemResponse toFeedItem(Post post);
}
