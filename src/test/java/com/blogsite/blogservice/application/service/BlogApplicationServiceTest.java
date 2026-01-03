package com.blogsite.blogservice.application.service;

import com.blogsite.blogservice.application.dto.BlogCreateRequest;
import com.blogsite.blogservice.application.dto.BlogResponse;
import com.blogsite.blogservice.application.service.impl.BlogApplicationServiceImpl;
import com.blogsite.blogservice.domain.model.*;
import com.blogsite.blogservice.repository.BlogPostRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class BlogApplicationServiceTest {

    private final BlogPostRepository repository =
            Mockito.mock(BlogPostRepository.class);

    private final BlogApplicationService service =
            new BlogApplicationServiceImpl(repository);

    @Test
    void createBlog_success() {

        BlogCreateRequest request = new BlogCreateRequest();
        request.setTitle("Title");
        request.setContent("Content");
        request.setAuthorId(1L);
        request.setCategory("Tech");
        request.setTags(List.of("Spring"));

        when(repository.save(any(BlogPost.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        BlogResponse response = service.createBlog(request, 1L);

        assertThat(response).isNotNull();
        assertThat(response.getTitle()).isEqualTo("Title");
        assertThat(response.getCategory()).isEqualTo("Tech");
    }
}
