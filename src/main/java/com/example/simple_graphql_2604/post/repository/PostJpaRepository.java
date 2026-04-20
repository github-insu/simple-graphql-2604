package com.example.simple_graphql_2604.post.repository;

import com.example.simple_graphql_2604.post.domain.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostJpaRepository extends JpaRepository<Post, Long> {
}
