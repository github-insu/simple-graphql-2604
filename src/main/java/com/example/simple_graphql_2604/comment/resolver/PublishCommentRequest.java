package com.example.simple_graphql_2604.comment.resolver;

public record PublishCommentRequest(
        Long postId,
        String body
) {
}
