package com.example.demo.evaluations.dto;

import com.example.demo.evaluations.entity.EvaluationEntity;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record EvaluationResponse(
        UUID id,
        UUID patientId,
        String patientFirstName,
        String patientLastName,
        String patientFullName,
        String pruebaId,
        int pruebaVersion,
        String pruebaShortName,
        String pruebaTitle,
        int ageYears,
        int ageMonths,
        Map<String, Object> context,
        Map<String, Object> answers,
        Map<String, Object> resultSummary,
        String notes,
        Instant createdAt
) {
    public static EvaluationResponse from(EvaluationEntity entity) {
        return new EvaluationResponse(
                entity.getId(),
                entity.getPatient().getId(),
                entity.getPatient().getFirstName(),
                entity.getPatient().getLastName(),
                entity.getPatient().getFullName(),
                entity.getPruebaId(),
                entity.getPruebaVersion(),
                entity.getPruebaShortName(),
                entity.getPruebaTitle(),
                entity.getAgeYears(),
                entity.getAgeMonths(),
                entity.getContext(),
                entity.getAnswers(),
                entity.getResultSummary(),
                entity.getNotes(),
                entity.getCreatedAt()
        );
    }
}
