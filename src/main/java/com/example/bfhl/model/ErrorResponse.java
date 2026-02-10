package com.example.bfhl.model;

public class ErrorResponse {
    public boolean is_success = false;
    public String message;

    public ErrorResponse(String message) {
        this.message = message;
    }
}
