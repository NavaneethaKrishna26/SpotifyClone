package com.example.spotifyclone.exception;

/**
 * Used when the client sends invalid data (400).
 */
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}

