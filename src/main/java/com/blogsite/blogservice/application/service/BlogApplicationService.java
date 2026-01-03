package com.blogsite.blogservice.application.service;

import com.blogsite.blogservice.application.dto.BlogCreateRequest;
import com.blogsite.blogservice.application.dto.BlogResponse;
import com.blogsite.blogservice.application.dto.BlogUpdateRequest;
import com.blogsite.blogservice.domain.model.BlogPost;

import java.time.LocalDateTime;
import java.util.List;

public interface BlogApplicationService {

    BlogResponse createBlog(BlogCreateRequest request, Long authorId);

    List<BlogResponse> getBlogsByCategory(String category);

    List<BlogResponse> getBlogsByCategoryAndDuration(
            String category,
            LocalDateTime from,
            LocalDateTime to
    );

    List<BlogResponse> getBlogsByAuthor(Long authorId);

    BlogResponse updateBlog(String blogId, Long authorId, BlogUpdateRequest request);

    void deleteBlog(Long authorId, String blogId);

    void addComment(String blogId, Long authorId, String content);

    void updateComment(String blogId, String commentId, Long userId, String content);

    void deleteComment(String blogId, String commentId, Long userId);

    void likeBlog(String blogId, Long userId);

    void unlikeBlog(String blogId, Long userId);

    List<BlogResponse> getAllBlogs();

}
