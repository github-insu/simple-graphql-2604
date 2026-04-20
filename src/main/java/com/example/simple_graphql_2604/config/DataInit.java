package com.example.simple_graphql_2604.config;

import com.example.simple_graphql_2604.post.domain.Post;
import com.example.simple_graphql_2604.post.repository.PostJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
@Slf4j
public class DataInit implements ApplicationRunner {

    private final PostJpaRepository postRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        Post post;
        for (int i = 0; i < 100; i++) {
            post = new Post(null, "test title " + (i+1), "test content " + (i+1));
            postRepository.save(post);
        }

        log.info("post init data success");
    }
}
