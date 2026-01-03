package com.blogsite.blogservice.repository;

import com.blogsite.blogservice.domain.model.BlogPost;
import com.blogsite.blogservice.domain.model.BlogStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BlogPostRepository extends MongoRepository<BlogPost, String> {

    // Fetch blogs by category
    List<BlogPost> findByCategory_NameAndStatus(
            String categoryName,
            BlogStatus status
    );

    // Fetch blogs by category and created date range
    List<BlogPost> findByCategory_NameAndCreatedAtBetweenAndStatus(
            String categoryName,
            LocalDateTime from,
            LocalDateTime to,
            BlogStatus status
    );

    // Fetch blogs by author
    List<BlogPost> findByAuthorIdAndStatus(
            Long authorId,
            BlogStatus status
    );

    // Fetch blog by id + author (for update/delete)
    Optional<BlogPost> findByIdAndAuthorIdAndStatus(
            String id,
            Long authorId,
            BlogStatus status
    );

    List<BlogPost> findAll();
}
