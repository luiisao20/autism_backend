package com.example.demo.evaluations.service;

import com.example.demo.common.ApiException;
import com.example.demo.common.PageResponse;
import com.example.demo.evaluations.dto.CreateEvaluationRequest;
import com.example.demo.evaluations.dto.EvaluationResponse;
import com.example.demo.evaluations.entity.EvaluationEntity;
import com.example.demo.evaluations.repository.EvaluationRepository;
import com.example.demo.patients.entity.PatientEntity;
import com.example.demo.patients.repository.PatientRepository;
import com.example.demo.users.entity.UserEntity;
import com.example.demo.users.repository.UserRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public PageResponse<EvaluationResponse> listByUser(
            UUID userUuid,
            UUID patientId,
            String patientQuery,
            String pruebaId,
            LocalDate dateFrom,
            LocalDate dateTo,
            int page,
            int size
    ) {
        if (patientId != null) {
            patientRepository.findByIdAndUserUuidAndDeletedAtIsNull(patientId, userUuid)
                    .orElseThrow(() -> ApiException.notFound("Paciente no encontrado: " + patientId));
        }

        Pageable pageable = PageResponse.toPageable(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));

        Specification<EvaluationEntity> spec = (root, cq, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.equal(root.get("user").get("uuid"), userUuid));
            predicates.add(cb.isNull(root.get("deletedAt")));

            if (patientId != null) {
                predicates.add(cb.equal(root.get("patient").get("id"), patientId));
            }
            if (patientQuery != null && !patientQuery.isBlank()) {
                String pattern = "%" + patientQuery.trim().toLowerCase() + "%";
                var patientJoin = root.join("patient");
                predicates.add(cb.or(
                        cb.like(cb.lower(patientJoin.get("firstName")), pattern),
                        cb.like(cb.lower(patientJoin.get("lastName")), pattern),
                        cb.like(cb.lower(patientJoin.get("fullName")), pattern)
                ));
            }
            if (pruebaId != null && !pruebaId.isBlank()) {
                predicates.add(cb.equal(root.get("pruebaId"), pruebaId.trim()));
            }
            if (dateFrom != null) {
                Instant fromInstant = dateFrom.atStartOfDay(ZoneOffset.UTC).toInstant();
                predicates.add(cb.greaterThanOrEqualTo(root.get("createdAt"), fromInstant));
            }
            if (dateTo != null) {
                Instant toExclusive = dateTo.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant();
                predicates.add(cb.lessThan(root.get("createdAt"), toExclusive));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        Page<EvaluationEntity> result = evaluationRepository.findAll(spec, pageable);
        return PageResponse.from(result, EvaluationResponse::from);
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
