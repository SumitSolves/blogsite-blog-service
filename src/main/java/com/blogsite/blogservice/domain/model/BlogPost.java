package com.blogsite.blogservice.domain.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Document(collection = "blog_posts")
public class BlogPost {

    @Id
    private String id;

    private String title;
    private String content;

    @Indexed
    private Long authorId;

    @Indexed
    private Category category;
    private List<Tag> tags;
    private List<Comment> comments = new ArrayList<>();
    private Set<Long> likes = new HashSet<>();

    @Indexed
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private BlogStatus status;

    public BlogPost() {}

    public BlogPost(String title, String content, Long authorId,
                    Category category, List<Tag> tags) {
        this.title = title;
        this.content = content;
        this.authorId = authorId;
        this.category = category;
        this.tags = tags;
        this.createdAt = LocalDateTime.now();
        this.status = BlogStatus.ACTIVE;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public void setTags(List<Tag> tags) {
        this.tags = tags;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }

    public Set<Long> getLikes() {
        return likes;
    }

    public void setLikes(Set<Long> likes) {
        this.likes = likes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public BlogStatus getStatus() {
        return status;
    }

    public void setStatus(BlogStatus status) {
        this.status = status;
    }

    public void addComment(Comment comment) {
        this.comments.add(comment);
    }

    public void updateComment(String commentId, String content, Long userId) {
        Comment comment = getComment(commentId);
        if (!comment.getAuthorId().equals(userId)) {
            throw new RuntimeException("Unauthorized to update this comment");
        }
        comment.setContent(content);
    }

    public void deleteComment(String commentId, Long userId) {
        Comment comment = getComment(commentId);
        if (!comment.getAuthorId().equals(userId)) {
            throw new RuntimeException("Unauthorized to delete comment");
        }
        comments.removeIf(c -> c.getId().equals(commentId));
    }

    public void addLike(Long userId) {
        likes.add(userId);
    }

    public void removeLike(Long userId) {
        likes.remove(userId);
    }

    private Comment getComment(String commentId) {
        return comments.stream()
                .filter(c -> c.getId().equals(commentId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Comment not found"));
    }

}
