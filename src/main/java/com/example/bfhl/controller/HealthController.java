package com.example.bfhl.controller;

import com.example.bfhl.model.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public ApiResponse<Void> health() {
        return new ApiResponse<>(
                true,
                "your_email@chitkara.edu.in",
                null
        );
    }
}
