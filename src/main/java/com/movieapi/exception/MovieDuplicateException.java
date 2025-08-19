package com.movieapi.exception;

public class MovieDuplicateException extends RuntimeException {
    
    public MovieDuplicateException(String message) {
        super(message);
    }
    
    public MovieDuplicateException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public MovieDuplicateException(String title) {
        super("Movie with title '" + title + "' already exists");
    }
}
