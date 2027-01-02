package com.example.demo.patients.service;

import com.example.demo.common.ApiException;
import com.example.demo.common.PageResponse;
import com.example.demo.patients.dto.PatientRequest;
import com.example.demo.patients.dto.PatientResponse;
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
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public PageResponse<PatientResponse> listByUser(UUID userUuid, String query, int page, int size) {
        Sort sort = Sort.by(
                Sort.Order.asc("lastName").ignoreCase(),
                Sort.Order.asc("firstName").ignoreCase()
        );
        Pageable pageable = PageResponse.toPageable(page, size, sort);

        Specification<PatientEntity> spec = (root, cq, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.equal(root.get("user").get("uuid"), userUuid));
            predicates.add(cb.isNull(root.get("deletedAt")));

            if (query != null && !query.isBlank()) {
                String pattern = "%" + query.trim().toLowerCase() + "%";
                predicates.add(cb.or(
                        cb.like(cb.lower(root.get("firstName")), pattern),
                        cb.like(cb.lower(root.get("lastName")), pattern),
                        cb.like(cb.lower(root.get("fullName")), pattern)
                ));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };

        Page<PatientEntity> result = patientRepository.findAll(spec, pageable);
        return PageResponse.from(result, PatientResponse::from);
    }

    @Transactional(readOnly = true)
    public PatientResponse getById(UUID id, UUID userUuid) {
        return PatientResponse.from(findActiveOwned(id, userUuid));
    }

    @Transactional
    public PatientResponse create(PatientRequest request, UUID userUuid) {
        UserEntity owner = userRepository.findById(userUuid)
                .orElseThrow(() -> ApiException.notFound("Usuario no encontrado"));

        String firstName = normalizeName(request.firstName());
        String lastName = normalizeName(request.lastName());

        PatientEntity entity = PatientEntity.builder()
                .user(owner)
                .firstName(firstName)
                .lastName(lastName)
                .fullName(firstName + " " + lastName)
                .birthDate(request.birthDate())
                .sex(trimOrNull(request.sex()))
                .education(trimOrNull(request.education()))
                .informantName(trimOrNull(request.informantName()))
                .informantRelationship(trimOrNull(request.informantRelationship()))
                .institution(trimOrNull(request.institution()))
                .build();

        return PatientResponse.from(patientRepository.save(entity));
    }

    @Transactional
    public PatientResponse update(UUID id, PatientRequest request, UUID userUuid) {
        PatientEntity entity = findActiveOwned(id, userUuid);
        String firstName = normalizeName(request.firstName());
        String lastName = normalizeName(request.lastName());
        entity.setFirstName(firstName);
        entity.setLastName(lastName);
        entity.setFullName(firstName + " " + lastName);
        entity.setBirthDate(request.birthDate());
        entity.setSex(trimOrNull(request.sex()));
        entity.setEducation(trimOrNull(request.education()));
        entity.setInformantName(trimOrNull(request.informantName()))
        ;
        entity.setInformantRelationship(trimOrNull(request.informantRelationship()));
        entity.setInstitution(trimOrNull(request.institution()));
        return PatientResponse.from(patientRepository.save(entity));
    }

    @Transactional
    public void softDelete(UUID id, UUID userUuid) {
        PatientEntity entity = findActiveOwned(id, userUuid);
        entity.setDeletedAt(Instant.now());
        patientRepository.save(entity);
    }

    private PatientEntity findActiveOwned(UUID id, UUID userUuid) {
        return patientRepository.findByIdAndUserUuidAndDeletedAtIsNull(id, userUuid)
                .orElseThrow(() -> ApiException.notFound("Paciente no encontrado: " + id));
    }

    private String normalizeName(String value) {
        return value.trim().replaceAll("\\s+", " ");
    }

    private String trimOrNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}
