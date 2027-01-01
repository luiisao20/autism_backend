package com.example.demo.patients.service;

import com.example.demo.common.ApiException;
import com.example.demo.patients.dto.PatientRequest;
import com.example.demo.patients.dto.PatientResponse;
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
public class PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<PatientResponse> listByUser(UUID userUuid) {
        return patientRepository.findAllByUserUuidAndDeletedAtIsNullOrderByCreatedAtDesc(userUuid)
                .stream()
                .map(PatientResponse::from)
                .toList();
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
        entity.setInformantName(trimOrNull(request.informantName()));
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
