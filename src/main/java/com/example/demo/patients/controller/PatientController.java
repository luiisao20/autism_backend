package com.example.demo.patients.controller;

import com.example.demo.common.PageResponse;
import com.example.demo.patients.dto.PatientRequest;
import com.example.demo.patients.dto.PatientResponse;
import com.example.demo.patients.service.PatientService;
import com.example.demo.security.AuthenticatedUser;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/pacientes")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @GetMapping
    public PageResponse<PatientResponse> list(
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @AuthenticationPrincipal AuthenticatedUser currentUser
    ) {
        return patientService.listByUser(currentUser.getUuid(), q, page, size);
    }

    @GetMapping("/{id}")
    public PatientResponse get(
            @PathVariable UUID id,
            @AuthenticationPrincipal AuthenticatedUser currentUser
    ) {
        return patientService.getById(id, currentUser.getUuid());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PatientResponse create(
            @Valid @RequestBody PatientRequest request,
            @AuthenticationPrincipal AuthenticatedUser currentUser
    ) {
        return patientService.create(request, currentUser.getUuid());
    }

    @PutMapping("/{id}")
    public PatientResponse update(
            @PathVariable UUID id,
            @Valid @RequestBody PatientRequest request,
            @AuthenticationPrincipal AuthenticatedUser currentUser
    ) {
        return patientService.update(id, request, currentUser.getUuid());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable UUID id,
            @AuthenticationPrincipal AuthenticatedUser currentUser
    ) {
        patientService.softDelete(id, currentUser.getUuid());
    }
}
