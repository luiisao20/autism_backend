package com.example.demo.evaluations.controller;

import com.example.demo.common.PageResponse;
import com.example.demo.evaluations.dto.CreateEvaluationRequest;
import com.example.demo.evaluations.dto.EvaluationResponse;
import com.example.demo.evaluations.service.EvaluationService;
import com.example.demo.security.AuthenticatedUser;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/api/evaluaciones")
@RequiredArgsConstructor
public class EvaluationController {

    private final EvaluationService evaluationService;

    @GetMapping
    public PageResponse<EvaluationResponse> list(
            @RequestParam(required = false) UUID patientId,
            @RequestParam(required = false) String patientQuery,
            @RequestParam(required = false) String pruebaId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @AuthenticationPrincipal AuthenticatedUser currentUser
    ) {
        return evaluationService.listByUser(
                currentUser.getUuid(),
                patientId,
                patientQuery,
                pruebaId,
                dateFrom,
                dateTo,
                page,
                size
        );
    }

    @GetMapping("/paciente/{patientId}")
    public PageResponse<EvaluationResponse> listByPatient(
            @PathVariable UUID patientId,
            @RequestParam(required = false) String pruebaId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @AuthenticationPrincipal AuthenticatedUser currentUser
    ) {
        return evaluationService.listByUser(
                currentUser.getUuid(),
                patientId,
                null,
                pruebaId,
                dateFrom,
                dateTo,
                page,
                size
        );
    }

    @GetMapping("/{id}")
    public EvaluationResponse get(
            @PathVariable UUID id,
            @AuthenticationPrincipal AuthenticatedUser currentUser
    ) {
        return evaluationService.getById(id, currentUser.getUuid());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EvaluationResponse create(
            @Valid @RequestBody CreateEvaluationRequest request,
            @AuthenticationPrincipal AuthenticatedUser currentUser
    ) {
        return evaluationService.create(request, currentUser.getUuid());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable UUID id,
            @AuthenticationPrincipal AuthenticatedUser currentUser
    ) {
        evaluationService.softDelete(id, currentUser.getUuid());
    }
}
