package com.example.demo.patients.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record PatientRequest(
        @NotBlank(message = "Los nombres son obligatorios")
        @Size(min = 2, max = 120, message = "Los nombres deben tener entre 2 y 120 caracteres")
        @Pattern(
                regexp = "^[\\p{L}][\\p{L}\\s'\\-.]*$",
                message = "Los nombres solo pueden contener letras y espacios"
        )
        String firstName,

        @NotBlank(message = "Los apellidos son obligatorios")
        @Size(min = 2, max = 120, message = "Los apellidos deben tener entre 2 y 120 caracteres")
        @Pattern(
                regexp = "^[\\p{L}][\\p{L}\\s'\\-.]*$",
                message = "Los apellidos solo pueden contener letras y espacios"
        )
        String lastName,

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
