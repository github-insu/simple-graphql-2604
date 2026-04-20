package com.example.simple_graphql_2604.post.resolver;

import com.example.simple_graphql_2604.post.domain.Post;
import com.example.simple_graphql_2604.post.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class PostResolver {

    private final PostService service;

    @QueryMapping
    public List<Post> getPostList() {
        return service.findPostAll();
    }

    @QueryMapping
    public Post getPost(@Argument Long id) {
        return service.findById(id);
    }

    @MutationMapping
    public Post publishPost(
            @Argument PublishPostRequest request
    ) {
        return service.publish(request);
    }
}
