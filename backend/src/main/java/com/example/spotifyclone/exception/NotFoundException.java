package com.example.spotifyclone.exception;

/**
 * Used when something is not found in the database (404).
 */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}

