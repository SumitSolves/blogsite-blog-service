package com.blogsite.blogservice.interfaces.exception;

public class BlogNotFoundException extends RuntimeException {

    public BlogNotFoundException(String message) {
        super(message);
    }
}
