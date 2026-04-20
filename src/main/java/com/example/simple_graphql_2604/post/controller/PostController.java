package com.example.simple_graphql_2604.post.controller;

import com.example.simple_graphql_2604.post.domain.Post;
import com.example.simple_graphql_2604.post.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    @GetMapping
    public List<Post> getPostList() {
        return postService.findPostAll();
    }

    @GetMapping("/{postId}")
    public Post getPost(@PathVariable("postId") Long id) {
        return postService.findById(id);
    }
}
