package com.example.simple_graphql_2604.comment.repository;

import com.example.simple_graphql_2604.comment.domain.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentJpaRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPostId(Long postId);
}
