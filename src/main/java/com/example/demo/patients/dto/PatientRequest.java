package com.example.demo.patients.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record PatientRequest(
        @NotBlank(message = "El nombre completo es obligatorio")
        @Size(max = 200)
        String fullName,

        @NotNull(message = "La fecha de nacimiento es obligatoria")
        @PastOrPresent(message = "La fecha de nacimiento no puede ser futura")
        LocalDate birthDate,

        @Size(max = 30)
        String sex,

        @Size(max = 120)
        String education,

        @Size(max = 200)
        String informantName,

        @Size(max = 100)
        String informantRelationship,

        @Size(max = 200)
        String institution
) {}
