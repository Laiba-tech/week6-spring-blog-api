package com.blogapi.controller;

import com.blogapi.model.entity.Post;
import com.blogapi.model.dto.PostRequest;
import com.blogapi.model.dto.PostResponse;
import com.blogapi.service.PostService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public PostResponse createPost(
            @Valid
            @RequestBody
            PostRequest post) {

        return postService.createPost(post);
    }

    @PutMapping("/{id}")
    public Post updatePost(
            @PathVariable Long id,
            @Valid @RequestBody Post updatedPost) {

        return postService.updatePost(
                id,
                updatedPost);
    }

    @DeleteMapping("/{id}")
    public String deletePost(
            @PathVariable Long id) {

        postService.deletePost(id);

        return "Post deleted successfully";
    }

    @GetMapping
    public Page<PostResponse>
    getAllPosts(

            @RequestParam(
                    defaultValue = "0")
            int page,

            @RequestParam(
                    defaultValue = "5")
            int size) {

        return postService
                .getAllPosts(
                        page,
                        size);
    }
}