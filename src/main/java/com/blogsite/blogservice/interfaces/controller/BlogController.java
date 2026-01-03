package com.blogsite.blogservice.interfaces.controller;

import com.blogsite.blogservice.application.dto.*;
import com.blogsite.blogservice.application.service.BlogApplicationService;
import com.blogsite.blogservice.domain.model.BlogPost;
import com.blogsite.blogservice.security.SecurityUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1.0/blogsite/blogs")
@Tag(name = "Blog APIs", description = "Operations related to blogs")
public class BlogController {

    private final BlogApplicationService blogApplicationService;

    public BlogController(BlogApplicationService blogApplicationService) {
        this.blogApplicationService = blogApplicationService;
    }

    /**
     * Add new blog
     * POST /api/v1.0/blogsite/blogs/add
     */
    @Operation(summary = "Create a new blog")
    @PostMapping("/add")
    public ResponseEntity<BlogResponse> createBlog(
            @Valid @RequestBody BlogCreateRequest request) {

        Long authorId = SecurityUtil.getCurrentUserId();
        BlogResponse response = blogApplicationService.createBlog(request, authorId);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Fetch all blogs
     * GET /api/v1.0/blogsite/blogs
     */
    @Operation(summary = "Get all blog-posts")
    @GetMapping
    public ResponseEntity<List<BlogResponse>> getAllBlogPosts(){
        return ResponseEntity.ok(blogApplicationService.getAllBlogs());
    }

    /**
     * Fetch blogs by category
     * GET /api/v1.0/blogsite/blogs/info/{category}
     */
    @Operation(summary = "Get blogs by category")
    @GetMapping("/info/{category}")
    public ResponseEntity<List<BlogResponse>> getBlogsByCategory(
            @PathVariable String category) {

        List<BlogResponse> blogs =
                blogApplicationService.getBlogsByCategory(category);

        return ResponseEntity.ok(blogs);
    }

    /**
     * Fetch blogs by category and duration
     * GET /api/v1.0/blogsite/blogs/get/{category}/{from}/{to}
     */
    @Operation(summary = "Get blogs by category and date range")
    @GetMapping("/get/{category}/{from}/{to}")
    public ResponseEntity<List<BlogResponse>> getBlogsByCategoryAndDuration(
            @PathVariable String category,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
/*
        LocalDateTime fromDate = LocalDateTime.parse(from);
        LocalDateTime toDate = LocalDateTime.parse(to);*/

        List<BlogResponse> blogs =
                blogApplicationService.getBlogsByCategoryAndDuration(
                        category, from, to);

        return ResponseEntity.ok(blogs);
    }

    /**
     * Fetch blogs by author
     * GET /api/v1.0/blogsite/blogs/user/{authorId}
     */
    @Operation(summary = "Get blogs by author")
    @GetMapping("/user/{authorId}")
    public ResponseEntity<List<BlogResponse>> getBlogsByAuthor(
            @PathVariable Long authorId) {

        List<BlogResponse> blogs =
                blogApplicationService.getBlogsByAuthor(authorId);

        return ResponseEntity.ok(blogs);
    }

    @Operation(summary = "Update blog by ID")
    @PutMapping("/update/{id}")
    public ResponseEntity<BlogResponse> updateBlog(
            @PathVariable String id,
            @RequestParam Long authorId,
            @Valid @RequestBody BlogUpdateRequest request) {

        BlogResponse response =
                blogApplicationService.updateBlog(id, authorId, request);

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete blog by ID")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteBlog(
            @PathVariable String id,
            @RequestParam Long authorId) {

        blogApplicationService.deleteBlog(authorId, id);
        return ResponseEntity.noContent().build();
    }

    /* =====================
       ADD COMMENT
       ===================== */
    @PostMapping("/{blogId}/comments")
    public ResponseEntity<Void> addComment(
            @PathVariable String blogId,
            @Valid @RequestBody CommentCreateRequest request) {

        Long userId = SecurityUtil.getCurrentUserId();

        blogApplicationService.addComment(blogId, userId, request.getContent());
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    /* =====================
       UPDATE COMMENT
       ===================== */
    @PutMapping("/{blogId}/comments/{commentId}")
    public ResponseEntity<Void> updateComment(
            @PathVariable String blogId,
            @PathVariable String commentId,
            @Valid @RequestBody CommentUpdateRequest request) {

        Long userId = SecurityUtil.getCurrentUserId();

        blogApplicationService.updateComment(
                blogId, commentId, userId, request.getContent());

        return ResponseEntity.ok().build();
    }

    /* =====================
       DELETE COMMENT
       ===================== */
    @DeleteMapping("/{blogId}/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(
            @PathVariable String blogId,
            @PathVariable String commentId) {

        Long userId = SecurityUtil.getCurrentUserId();

        blogApplicationService.deleteComment(blogId, commentId, userId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{blogId}/like")
    public ResponseEntity<Void> likeBlog(@PathVariable String blogId) {

        Long userId = SecurityUtil.getCurrentUserId();
        blogApplicationService.likeBlog(blogId, userId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{blogId}/unlike")
    public ResponseEntity<Void> unlikeBlog(@PathVariable String blogId) {

        Long userId = SecurityUtil.getCurrentUserId();
        blogApplicationService.unlikeBlog(blogId, userId);
        return ResponseEntity.noContent().build();
    }
}
