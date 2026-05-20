package com.blogapi.model.dto;

import jakarta.validation.constraints.NotBlank;

public class PostRequest {

    @NotBlank(
            message =
                    "Title is required")
    private String title;

    @NotBlank(
            message =
                    "Content is required")
    private String content;

    @NotBlank(
            message =
                    "Author is required")
    private String author;

    private Long categoryId;

    public String getTitle() {
        return title;
    }

    public void setTitle(
            String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(
            String content) {
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(
            String author) {
        this.author = author;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(
            Long categoryId) {
        this.categoryId =
                categoryId;
    }
}