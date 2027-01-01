package com.example.demo.evaluations.service;

import com.example.demo.common.ApiException;
import com.example.demo.evaluations.dto.CreateEvaluationRequest;
import com.example.demo.evaluations.dto.EvaluationResponse;
import com.example.demo.evaluations.entity.EvaluationEntity;
import com.example.demo.evaluations.repository.EvaluationRepository;
import com.example.demo.patients.entity.PatientEntity;
import com.example.demo.patients.repository.PatientRepository;
import com.example.demo.users.entity.UserEntity;
import com.example.demo.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<EvaluationResponse> listByUser(UUID userUuid) {
        return evaluationRepository.findAllByUserUuidAndDeletedAtIsNullOrderByCreatedAtDesc(userUuid)
                .stream()
                .map(EvaluationResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<EvaluationResponse> listByPatient(UUID patientId, UUID userUuid) {
        patientRepository.findByIdAndUserUuidAndDeletedAtIsNull(patientId, userUuid)
                .orElseThrow(() -> ApiException.notFound("Paciente no encontrado: " + patientId));

        return evaluationRepository
                .findAllByUserUuidAndPatientIdAndDeletedAtIsNullOrderByCreatedAtDesc(userUuid, patientId)
                .stream()
                .map(EvaluationResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public EvaluationResponse getById(UUID id, UUID userUuid) {
        EvaluationEntity entity = evaluationRepository.findByIdAndUserUuidAndDeletedAtIsNull(id, userUuid)
                .orElseThrow(() -> ApiException.notFound("Evaluación no encontrada: " + id));
        return EvaluationResponse.from(entity);
    }

    @Transactional
    public EvaluationResponse create(CreateEvaluationRequest request, UUID userUuid) {
        UserEntity user = userRepository.findById(userUuid)
                .orElseThrow(() -> ApiException.notFound("Usuario no encontrado"));

        PatientEntity patient = patientRepository
                .findByIdAndUserUuidAndDeletedAtIsNull(request.patientId(), userUuid)
                .orElseThrow(() -> ApiException.notFound("Paciente no encontrado: " + request.patientId()));

        EvaluationEntity entity = EvaluationEntity.builder()
                .user(user)
                .patient(patient)
                .pruebaId(request.pruebaId().trim())
                .pruebaVersion(Math.max(1, request.pruebaVersion()))
                .pruebaShortName(trimOrNull(request.pruebaShortName()))
                .pruebaTitle(trimOrNull(request.pruebaTitle()))
                .ageYears(request.ageYears())
                .ageMonths(request.ageMonths())
                .context(request.context())
                .answers(request.answers())
                .resultSummary(request.resultSummary())
                .notes(trimOrNull(request.notes()))
                .build();

        return EvaluationResponse.from(evaluationRepository.save(entity));
    }

    @Transactional
    public void softDelete(UUID id, UUID userUuid) {
        EvaluationEntity entity = evaluationRepository.findByIdAndUserUuidAndDeletedAtIsNull(id, userUuid)
                .orElseThrow(() -> ApiException.notFound("Evaluación no encontrada: " + id));
        entity.setDeletedAt(Instant.now());
        evaluationRepository.save(entity);
    }

    private String trimOrNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}
