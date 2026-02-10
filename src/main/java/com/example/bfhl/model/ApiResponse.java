package com.example.bfhl.model;

public class ApiResponse<T> {
    public boolean is_success;
    public String official_email;
    public T data;

    public ApiResponse(boolean success, String email, T data) {
        this.is_success = success;
        this.official_email = email;
        this.data = data;
    }
}
