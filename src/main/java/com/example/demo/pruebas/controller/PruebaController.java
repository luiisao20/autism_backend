package com.example.demo.pruebas.controller;

import com.example.demo.common.PageResponse;
import com.example.demo.pruebas.document.PruebaDocument;
import com.example.demo.pruebas.dto.PruebaSummaryResponse;
import com.example.demo.pruebas.dto.PruebaUpsertRequest;
import com.example.demo.pruebas.service.PruebaService;
import com.example.demo.security.AuthenticatedUser;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pruebas")
@RequiredArgsConstructor
public class PruebaController {

  private final PruebaService pruebaService;

  @GetMapping
  public PageResponse<PruebaSummaryResponse> listarActivas(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "100") int size) {
    return pruebaService.listarActivas(page, size);
  }

  @GetMapping("/{pruebaId}")
  public PruebaDocument obtenerActiva(@PathVariable String pruebaId) {
    return pruebaService.obtenerActiva(pruebaId);
  }

  @GetMapping("/{pruebaId}/versiones")
  public List<PruebaSummaryResponse> listarVersiones(@PathVariable String pruebaId) {
    return pruebaService.listarVersiones(pruebaId);
  }

  @GetMapping("/{pruebaId}/versiones/{version}")
  public PruebaDocument obtenerVersion(@PathVariable String pruebaId, @PathVariable int version) {
    return pruebaService.obtenerVersion(pruebaId, version);
  }

  @PutMapping("/{pruebaId}")
  public PruebaDocument crearNuevaVersion(
      @PathVariable String pruebaId,
      @Valid @RequestBody PruebaUpsertRequest request,
      @AuthenticationPrincipal AuthenticatedUser currentUser) {
    return pruebaService.crearNuevaVersion(pruebaId, request, currentUser.getUuid().toString());
  }

  @PostMapping("/{pruebaId}/versiones/{version}/activar")
  public PruebaDocument activarVersion(
      @PathVariable String pruebaId,
      @PathVariable int version,
      @AuthenticationPrincipal AuthenticatedUser currentUser) {
    return pruebaService.activarVersion(pruebaId, version, currentUser.getUuid().toString());
  }
}
