package com.example.simple_graphql_2604.comment.service;

import com.example.simple_graphql_2604.comment.domain.Comment;
import com.example.simple_graphql_2604.comment.repository.CommentJpaRepository;
import com.example.simple_graphql_2604.comment.resolver.PublishCommentRequest;
import com.example.simple_graphql_2604.post.domain.Post;
import com.example.simple_graphql_2604.post.repository.PostJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentJpaRepository repository;
    private final PostJpaRepository postRepository;

    @Transactional(readOnly=true)
    public List<Comment> findCommentAllByPostId(Long postId) {
        return repository.findByPostId(postId);
    }

    @Transactional(readOnly = true)
    public Comment findCommentById(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("입력한 정보를 다시 확인해 주세요.")
        );
    }

    @Transactional
    public Comment publish(PublishCommentRequest request) {
        Post post = postRepository.findById(request.postId()).orElseThrow(
                () -> new IllegalArgumentException("post가 존재하지 않습니다.")
        );

        Comment comment = new Comment(null, request.body(), post);
        return repository.save(comment);
    }
}
