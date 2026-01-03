package com.blogsite.blogservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI blogServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Blog Service API")
                        .description("APIs for managing blogs in Blog Site application")
                        .version("v1.0"));
    }
}
