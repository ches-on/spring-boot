package com.example.blogger.controller;

import com.example.blogger.model.Post;
import com.example.blogger.service.PostService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public Post createPost(
            @RequestBody Post post,
            Authentication authentication) {
        return postService.create(post, authentication.getName());
    }

    @GetMapping
    public List<Post> getAllPosts() {
        return postService.getAll();
    }

    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Long id) {
        postService.delete(id);
    }
}
