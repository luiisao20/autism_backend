package com.example.demo.evaluations.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Map;
import java.util.UUID;

public record CreateEvaluationRequest(
        @NotNull(message = "El paciente es obligatorio")
        UUID patientId,

        @NotBlank(message = "El identificador de la prueba es obligatorio")
        @Size(max = 80)
        String pruebaId,

        @Min(value = 1, message = "La versión de la prueba debe ser mayor o igual a 1")
        int pruebaVersion,

        @Size(max = 80)
        String pruebaShortName,

        @Size(max = 255)
        String pruebaTitle,

        @Min(0)
        int ageYears,

        @Min(0)
        int ageMonths,

        Map<String, Object> context,

        @NotNull(message = "Las respuestas son obligatorias")
        Map<String, Object> answers,

        Map<String, Object> resultSummary,

        @Size(max = 4000)
        String notes
) {}
