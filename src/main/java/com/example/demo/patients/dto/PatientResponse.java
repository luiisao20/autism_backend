package com.example.demo.patients.dto;

import com.example.demo.patients.entity.PatientEntity;

import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

public record PatientResponse(
        UUID id,
        UUID userUuid,
        String firstName,
        String lastName,
        String fullName,
        LocalDate birthDate,
        int ageYears,
        int ageMonths,
        String sex,
        String education,
        String informantName,
        String informantRelationship,
        String institution,
        Instant createdAt,
        Instant updatedAt
) {
    public static PatientResponse from(PatientEntity entity) {
        Period period = Period.between(entity.getBirthDate(), LocalDate.now());
        int years = Math.max(0, period.getYears());
        int months = Math.max(0, period.getMonths());

        return new PatientResponse(
                entity.getId(),
                entity.getUser().getUuid(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getFullName(),
                entity.getBirthDate(),
                years,
                months,
                entity.getSex(),
                entity.getEducation(),
                entity.getInformantName(),
                entity.getInformantRelationship(),
                entity.getInstitution(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
