package com.example.demo.patients.repository;

import com.example.demo.patients.entity.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface PatientRepository
        extends JpaRepository<PatientEntity, UUID>, JpaSpecificationExecutor<PatientEntity> {

    Optional<PatientEntity> findByIdAndUserUuidAndDeletedAtIsNull(UUID id, UUID userUuid);
}
