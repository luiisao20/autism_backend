package com.example.demo.users.dto;

public record LoginResponse(
        String token,
        UserResponse user
) {}
