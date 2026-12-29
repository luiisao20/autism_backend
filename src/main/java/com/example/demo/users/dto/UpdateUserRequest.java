package com.example.demo.users.dto;

import com.example.demo.users.entity.UserRole;
import com.example.demo.users.entity.UserStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record UpdateUserRequest(
        @Size(max = 100)
        String name,

        @Size(max = 100)
        String lastName,

        @Email(message = "Correo inválido")
        @Size(max = 180)
        String email,

        @Size(min = 8, max = 100, message = "La contraseña debe tener al menos 8 caracteres")
        String password,

        UserRole role,

        UserStatus status
) {}
