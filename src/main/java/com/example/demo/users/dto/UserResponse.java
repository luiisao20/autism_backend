package com.example.demo.users.dto;

import com.example.demo.users.entity.UserEntity;
import com.example.demo.users.entity.UserRole;
import com.example.demo.users.entity.UserStatus;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(
        UUID uuid,
        Instant createdAt,
        String name,
        String lastName,
        String email,
        UserRole role,
        UserStatus status
) {
    public static UserResponse from(UserEntity entity) {
        return new UserResponse(
                entity.getUuid(),
                entity.getCreatedAt(),
                entity.getName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getRole(),
                entity.getStatus()
        );
    }
}
