package com.movieapi.exception;

public class MovieNotFoundException extends RuntimeException {
    
    public MovieNotFoundException(String message) {
        super(message);
    }
    
    public MovieNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public MovieNotFoundException(Long id) {
        super("Movie not found with id: " + id);
    }
}
