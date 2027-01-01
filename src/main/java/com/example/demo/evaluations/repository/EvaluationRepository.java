package com.example.demo.evaluations.repository;

import com.example.demo.evaluations.entity.EvaluationEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EvaluationRepository extends JpaRepository<EvaluationEntity, UUID> {

    @EntityGraph(attributePaths = {"patient"})
    List<EvaluationEntity> findAllByUserUuidAndDeletedAtIsNullOrderByCreatedAtDesc(UUID userUuid);

    @EntityGraph(attributePaths = {"patient"})
    List<EvaluationEntity> findAllByUserUuidAndPatientIdAndDeletedAtIsNullOrderByCreatedAtDesc(
            UUID userUuid,
            UUID patientId
    );

    @EntityGraph(attributePaths = {"patient"})
    Optional<EvaluationEntity> findByIdAndUserUuidAndDeletedAtIsNull(UUID id, UUID userUuid);
}
