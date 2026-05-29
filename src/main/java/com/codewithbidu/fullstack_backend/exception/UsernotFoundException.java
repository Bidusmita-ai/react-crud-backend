package com.codewithbidu.fullstack_backend.exception;

public class UsernotFoundException extends RuntimeException{
    public UsernotFoundException(Long id) {
        super("Could not find the user with id" + id);
    }
}
