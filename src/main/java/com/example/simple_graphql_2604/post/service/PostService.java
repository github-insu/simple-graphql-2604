package com.example.simple_graphql_2604.post.service;

import com.example.simple_graphql_2604.post.domain.Post;
import com.example.simple_graphql_2604.post.repository.PostJpaRepository;
import com.example.simple_graphql_2604.post.resolver.PublishPostRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostJpaRepository repository;

    @Transactional(readOnly = true)
    public List<Post> findPostAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Post findById(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("입력한 정보를 다시 확인해 주세요.")
        );
    }

    @Transactional
    public Post publish(PublishPostRequest request) {
        Post post = new Post(null, request.title(), request.content(), null);
        return repository.save(post);
    }
}
