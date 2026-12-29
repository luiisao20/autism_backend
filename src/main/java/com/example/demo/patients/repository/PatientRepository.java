package com.example.demo.patients.repository;

import com.example.demo.patients.entity.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PatientRepository extends JpaRepository<PatientEntity, UUID> {
    List<PatientEntity> findAllByUserUuidAndDeletedAtIsNullOrderByCreatedAtDesc(UUID userUuid);
    Optional<PatientEntity> findByIdAndUserUuidAndDeletedAtIsNull(UUID id, UUID userUuid);
}
