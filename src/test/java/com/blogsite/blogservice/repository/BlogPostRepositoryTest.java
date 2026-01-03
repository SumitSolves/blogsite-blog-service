package com.blogsite.blogservice.repository;

import com.blogsite.blogservice.domain.model.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;


import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataMongoTest
class BlogPostRepositoryTest {

    @Autowired
    private BlogPostRepository repository;

    private BlogPost createBlog() {
        return new BlogPost(
                "Test Title",
                "Test Content",
                1L,
                new Category("Tech", null),
                List.of(new Tag("Spring"))
        );
    }

    @Test
    void shouldFindByCategory() {
        repository.save(createBlog());

        List<BlogPost> blogs =
                repository.findByCategory_NameAndStatus("Tech", BlogStatus.ACTIVE);

        assertThat(blogs).isNotEmpty();
    }

    @Test
    void shouldFindByCategoryAndDateRange() {

        BlogPost blog = createBlog();
        repository.save(blog);

        List<BlogPost> blogs =
                repository.findByCategory_NameAndCreatedAtBetweenAndStatus(
                        "Tech",
                        blog.getCreatedAt().minusDays(1),
                        blog.getCreatedAt().plusDays(1),
                        BlogStatus.ACTIVE
                );

        assertThat(blogs).isNotEmpty();
    }

}
