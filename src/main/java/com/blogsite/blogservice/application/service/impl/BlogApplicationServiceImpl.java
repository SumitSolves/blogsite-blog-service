package com.blogsite.blogservice.application.service.impl;

import com.blogsite.blogservice.application.dto.BlogCreateRequest;
import com.blogsite.blogservice.application.dto.BlogResponse;
import com.blogsite.blogservice.application.dto.BlogUpdateRequest;
import com.blogsite.blogservice.application.service.BlogApplicationService;
import com.blogsite.blogservice.domain.model.*;
import com.blogsite.blogservice.interfaces.exception.BlogNotFoundException;
import com.blogsite.blogservice.repository.BlogPostRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlogApplicationServiceImpl implements BlogApplicationService {

    private final BlogPostRepository blogPostRepository;

    public BlogApplicationServiceImpl(BlogPostRepository blogPostRepository) {
        this.blogPostRepository = blogPostRepository;
    }

    @Override
    public BlogResponse createBlog(BlogCreateRequest request, Long authorId) {

        Category category = new Category(request.getCategory(), null);

        List<Tag> tags = request.getTags()
                .stream()
                .map(Tag::new)
                .collect(Collectors.toList());

        BlogPost blogPost = new BlogPost(
                request.getTitle(),
                request.getContent(),
                authorId,
                category,
                tags
        );

        BlogPost saved = blogPostRepository.save(blogPost);

        return mapToResponse(saved);
    }

    @Override
    public List<BlogResponse> getBlogsByCategory(String category) {
        return blogPostRepository
                .findByCategory_NameAndStatus(category, BlogStatus.ACTIVE)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<BlogResponse> getBlogsByCategoryAndDuration(
            String category,
            LocalDateTime from,
            LocalDateTime to) {

        return blogPostRepository
                .findByCategory_NameAndCreatedAtBetweenAndStatus(
                        category, from, to, BlogStatus.ACTIVE)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<BlogResponse> getBlogsByAuthor(Long authorId) {
        return blogPostRepository
                .findByAuthorIdAndStatus(authorId, BlogStatus.ACTIVE)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /* ======================
       Mapping (Private)
       ====================== */

    private BlogResponse mapToResponse(BlogPost blogPost) {

        BlogResponse response = new BlogResponse();
        response.setId(blogPost.getId());
        response.setTitle(blogPost.getTitle());
        response.setContent(blogPost.getContent());
        response.setAuthorId(blogPost.getAuthorId());
        response.setCategory(blogPost.getCategory().getName());
       // response.setCreatedAt(blogPost.getCreatedAt());

        List<String> tags = blogPost.getTags()
                .stream()
                .map(Tag::getName)
                .collect(Collectors.toList());

        response.setTags(tags);
        response.setComments(blogPost.getComments());
        response.setLikes(blogPost.getLikes());
        return response;
    }

    @Override
    public BlogResponse updateBlog(
            String blogId,
            Long authorId,
            BlogUpdateRequest request) {

        BlogPost blog = blogPostRepository
                .findByIdAndAuthorIdAndStatus(
                        blogId, authorId, BlogStatus.ACTIVE)
                .orElseThrow(() ->
                        new BlogNotFoundException("Blog not found"));
        blog.setTitle(request.getTitle());
        blog.setContent(request.getContent());

        if (request.getCategory() != null) {
            blog.setCategory(new Category(request.getCategory(), null));
        }

        if (request.getTags() != null) {
            blog.setTags(
                    request.getTags().stream()
                            .map(Tag::new)
                            .collect(Collectors.toList())
            );
        }

        return mapToResponse(blogPostRepository.save(blog));
    }

    /* =====================
       DELETE BLOG (SOFT)
       ===================== */
    @Override
    public void deleteBlog(Long authorId, String blogId) {

        BlogPost blog = blogPostRepository
                .findByIdAndAuthorIdAndStatus(
                        blogId, authorId, BlogStatus.ACTIVE)
                .orElseThrow(() ->
                        new BlogNotFoundException("Blog not found"));

        blog.setStatus(BlogStatus.DELETED);
        blogPostRepository.save(blog);
    }

    @Override
    public void addComment(String blogId, Long authorId, String content) {

        BlogPost blog = blogPostRepository.findById(blogId)
                .orElseThrow(() ->
                        new BlogNotFoundException("Blog not found"));

        blog.addComment(new Comment(content, authorId));
        blogPostRepository.save(blog);
    }

    @Override
    public void updateComment(String blogId, String commentId, Long userId, String content) {

        BlogPost blog = blogPostRepository.findById(blogId)
                .orElseThrow(() ->
                        new BlogNotFoundException("Blog not found"));

        blog.updateComment(commentId, content, userId);
        blogPostRepository.save(blog);
    }

    @Override
    public void deleteComment(String blogId, String commentId, Long userId) {
        BlogPost blog = blogPostRepository.findById(blogId)
                .orElseThrow(() ->
                        new BlogNotFoundException("Blog not found"));

        blog.deleteComment(commentId, userId);
        blogPostRepository.save(blog);
    }

    @Override
    public void likeBlog(String blogId, Long userId) {

        BlogPost blog = blogPostRepository.findById(blogId)
                .orElseThrow(() ->
                        new BlogNotFoundException("Blog not found"));

        blog.addLike(userId);
        blogPostRepository.save(blog);
    }

    @Override
    public void unlikeBlog(String blogId, Long userId) {

        BlogPost blog = blogPostRepository.findById(blogId)
                .orElseThrow(() ->
                        new BlogNotFoundException("Blog not found"));

        blog.removeLike(userId);
        blogPostRepository.save(blog);
    }

    @Override
    public List<BlogResponse> getAllBlogs() {
        List<BlogPost> blogPosts = blogPostRepository.findAll();
        //List<BlogResponse> blogResponses = blogs.stream().map(this::mapToResponse).toList();

        return blogPosts.stream().map(this::mapToResponse).toList();

    }

}
