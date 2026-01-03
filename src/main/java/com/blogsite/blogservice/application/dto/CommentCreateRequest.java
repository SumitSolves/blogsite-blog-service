package com.blogsite.blogservice.application.dto;

import jakarta.validation.constraints.NotBlank;

public class CommentCreateRequest {

    @NotBlank
    private String content;

    public String getContent() {
        return content;
    }
}

