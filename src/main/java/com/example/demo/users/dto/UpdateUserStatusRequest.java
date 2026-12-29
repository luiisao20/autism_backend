package com.example.demo.users.dto;

import com.example.demo.users.entity.UserStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateUserStatusRequest(
        @NotNull(message = "El estado es obligatorio")
        UserStatus status
) {}
