package com.blogapi.controller;

import com.blogapi.model.entity.Comment;
import com.blogapi.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(
            CommentService commentService) {

        this.commentService =
                commentService;
    }

    @PostMapping
    public Comment createComment(
            @Valid
            @RequestBody
            Comment comment) {

        return commentService
                .createComment(
                        comment);
    }

    @GetMapping(
            "/post/{postId}")
    public List<Comment>
    getCommentsByPost(
            @PathVariable
            Long postId) {

        return commentService
                .getCommentsByPost(
                        postId);
    }
}