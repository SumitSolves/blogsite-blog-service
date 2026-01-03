package com.blogsite.blogservice.interfaces.controller;

import com.blogsite.blogservice.application.dto.BlogCreateRequest;
import com.blogsite.blogservice.application.dto.BlogResponse;
import com.blogsite.blogservice.application.service.BlogApplicationService;
import com.blogsite.blogservice.interfaces.exception.GlobalExceptionHandler;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BlogController.class)
@Import(GlobalExceptionHandler.class)
class BlogControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BlogApplicationService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createBlog_success() throws Exception {

        BlogCreateRequest request = new BlogCreateRequest();
        request.setTitle("Title");
        request.setContent("Content");
        request.setAuthorId(1L);
        request.setCategory("Tech");
        request.setTags(List.of("Spring"));

        BlogResponse response = new BlogResponse();
        response.setId("1");
        response.setTitle("Title");

        when(service.createBlog(any(),any()))
                .thenReturn(response);

        mockMvc.perform(post("/api/v1.0/blogsite/blogs/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());
    }

    @Test
    void createBlog_validationFailure() throws Exception {

        BlogCreateRequest request = new BlogCreateRequest(); // invalid

        mockMvc.perform(post("/api/v1.0/blogsite/blogs/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getBlogsByCategory_success() throws Exception {

        BlogResponse response = new BlogResponse();
        response.setId("1");
        response.setTitle("Test");

        when(service.getBlogsByCategory("Tech"))
                .thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1.0/blogsite/blogs/info/Tech"))
                .andExpect(status().isOk());
    }

    @Test
    void getBlogsByAuthor_success() throws Exception {

        when(service.getBlogsByAuthor(1L))
                .thenReturn(List.of());

        mockMvc.perform(get("/api/v1.0/blogsite/blogs/user/1"))
                .andExpect(status().isOk());
    }
   /* @Test
    void getBlogsByCategoryAndDuration_invalidDate_shouldReturnBadRequest() throws Exception {

        mockMvc.perform(get("/api/v1.0/blogsite/blogs/get/Tech/abc/xyz"))
                .andExpect(status().isBadRequest());
    }*/


}
