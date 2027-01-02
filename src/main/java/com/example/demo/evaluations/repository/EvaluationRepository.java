package com.example.demo.evaluations.repository;

import com.example.demo.evaluations.entity.EvaluationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface EvaluationRepository
        extends JpaRepository<EvaluationEntity, UUID>, JpaSpecificationExecutor<EvaluationEntity> {

    @Override
    @EntityGraph(attributePaths = {"patient"})
    Page<EvaluationEntity> findAll(Specification<EvaluationEntity> spec, Pageable pageable);

    @EntityGraph(attributePaths = {"patient"})
    Optional<EvaluationEntity> findByIdAndUserUuidAndDeletedAtIsNull(UUID id, UUID userUuid);
}
