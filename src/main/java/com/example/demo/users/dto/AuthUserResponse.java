package com.example.demo.users.dto;

import com.example.demo.users.entity.UserEntity;
import com.example.demo.users.entity.UserRole;

public record AuthUserResponse(
        String name,
        String lastName,
        String email,
        UserRole role
) {
    public static AuthUserResponse from(UserEntity entity) {
        return new AuthUserResponse(
                entity.getName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getRole()
        );
    }
}
