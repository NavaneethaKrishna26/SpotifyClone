package com.example.spotifyclone.exception;

import java.time.Instant;

/**
 * Simple error response for the frontend.
 *
 * Example:
 * {
 *   "timestamp": "2026-01-25T10:00:00Z",
 *   "status": 400,
 *   "message": "Email already exists"
 * }
 */
public class ApiErrorResponse {

    private Instant timestamp;
    private int status;
    private String message;

    public ApiErrorResponse() {
    }

    public ApiErrorResponse(Instant timestamp, int status, String message) {
        this.timestamp = timestamp;
        this.status = status;
        this.message = message;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

