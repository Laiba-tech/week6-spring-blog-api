package com.blogapi.service;

import com.blogapi.exception.ResourceNotFoundException;
import com.blogapi.model.entity.Category;
import com.blogapi.model.entity.Post;
import com.blogapi.model.dto.PostRequest;
import com.blogapi.model.dto.PostResponse;
import com.blogapi.repository.CategoryRepository;
import com.blogapi.repository.PostRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;

@Service
public class PostService {

    private static final Logger log =
            LoggerFactory.getLogger(
                    PostService.class);

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;

    public PostService(PostRepository postRepository,
                       CategoryRepository categoryRepository) {
        this.postRepository = postRepository;
        this.categoryRepository = categoryRepository;
    }

    public PostResponse createPost(
            PostRequest request) {

        log.info(
                "Creating post: {}",
                request.getTitle());

        Category category =
                categoryRepository.findById(
                                request.getCategoryId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Category not found"));

        Post post = new Post();

        post.setTitle(
                request.getTitle());

        post.setContent(
                request.getContent());

        post.setAuthor(
                request.getAuthor());

        post.setCategory(
                category);

        post.setCreatedAt(
                LocalDateTime.now());

        post.setUpdatedAt(
                LocalDateTime.now());

        Post savedPost =
                postRepository.save(post);

        return mapToResponse(
                savedPost);
    }

    public Page<PostResponse>
    getAllPosts(
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size);

        log.info(
                "Fetching posts page {} size {}",
                page,
                size);

        return postRepository
                .findAll(
                        pageable)
                .map(
                        this::mapToResponse);
    }

    public Post updatePost(Long id,
                           Post updatedPost) {

        log.info(
                "Updating post id: {}",
                id);

        Post existingPost = postRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Post not found"));

        existingPost.setTitle(updatedPost.getTitle());
        existingPost.setContent(updatedPost.getContent());
        existingPost.setAuthor(updatedPost.getAuthor());

        existingPost.setUpdatedAt(LocalDateTime.now());

        return postRepository.save(existingPost);
    }

    public void deletePost(Long id) {

        log.info(
                "Deleting post id: {}",
                id);

        Post post = postRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Post not found"));

        postRepository.delete(post);
    }

    private PostResponse mapToResponse(
            Post post) {

        PostResponse response =
                new PostResponse();

        response.setId(
                post.getId());

        response.setTitle(
                post.getTitle());

        response.setContent(
                post.getContent());

        response.setAuthor(
                post.getAuthor());

        response.setCategoryName(
                post.getCategory()
                        .getName());

        response.setCreatedAt(
                post.getCreatedAt());

        response.setUpdatedAt(
                post.getUpdatedAt());

        return response;
    }
}