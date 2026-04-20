package com.example.simple_graphql_2604.comment.resolver;

import com.example.simple_graphql_2604.comment.domain.Comment;
import com.example.simple_graphql_2604.comment.service.CommentService;
import com.example.simple_graphql_2604.post.domain.Post;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CommentResolver {

    private final CommentService service;

    @SchemaMapping(typeName = "Post", field = "comments")
    // GraphQL이 만든 post를 넘겨 받음. 따라서 @Argument로 받을 필요 없음
    public List<Comment> getCommentList(Post post) {
        return service.findCommentAllByPostId(post.getId());
    }

    @QueryMapping
    public Comment getComment(@Argument Long id) {
        return service.findCommentById(id);
    }

    @MutationMapping
    public Comment publishComment(@Argument PublishCommentRequest request) {
        return service.publish(request);
    }
}
