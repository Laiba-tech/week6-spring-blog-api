package com.blogapi.service;

import com.blogapi.exception.ResourceNotFoundException;
import com.blogapi.model.entity.Comment;
import com.blogapi.model.entity.Post;
import com.blogapi.repository.CommentRepository;
import com.blogapi.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public CommentService(
            CommentRepository commentRepository,
            PostRepository postRepository) {

        this.commentRepository =
                commentRepository;

        this.postRepository =
                postRepository;
    }

    public Comment createComment(
            Comment comment) {

        Long postId =
                comment.getPost()
                        .getId();

        Post post =
                postRepository.findById(
                                postId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Post not found"));

        comment.setPost(post);

        return commentRepository
                .save(comment);
    }

    public List<Comment>
    getCommentsByPost(
            Long postId) {

        return commentRepository
                .findByPostId(postId);
    }
}