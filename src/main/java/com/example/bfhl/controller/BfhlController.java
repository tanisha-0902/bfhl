package com.example.bfhl.controller;

import com.example.bfhl.exception.BadRequestException;
import com.example.bfhl.model.ApiResponse;
import com.example.bfhl.service.MathService;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    private final MathService mathService;
    private final String EMAIL = "your_email@chitkara.edu.in";

    public BfhlController(MathService mathService) {
        this.mathService = mathService;
    }

    @PostMapping
    public ApiResponse<?> handle(@RequestBody Map<String, Object> body) {

        if (body.size() != 1)
            throw new BadRequestException("Exactly one key required");

        String key = body.keySet().iterator().next();
        Object value = body.get(key);

        Object result;

        switch (key) {
            case "fibonacci" -> result = mathService.fibonacci((int) value);
            case "prime" -> result = mathService.primes((List<Integer>) value);
            case "lcm" -> result = mathService.lcm((List<Integer>) value);
            case "hcf" -> result = mathService.hcf((List<Integer>) value);
            default -> throw new BadRequestException("Invalid key");
        }

        return new ApiResponse<>(true, EMAIL, result);
    }
}
