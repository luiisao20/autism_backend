package com.example.demo.pruebas.service;

import com.example.demo.common.ApiException;
import com.example.demo.common.PageResponse;
import com.example.demo.pruebas.document.PruebaDocument;
import com.example.demo.pruebas.dto.PruebaSummaryResponse;
import com.example.demo.pruebas.dto.PruebaUpsertRequest;
import com.example.demo.pruebas.repository.PruebaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PruebaService {

    private final PruebaRepository pruebaRepository;

    public PageResponse<PruebaSummaryResponse> listarActivas(int page, int size) {
        Pageable pageable = PageResponse.toPageable(page, size, Sort.by(Sort.Direction.ASC, "pruebaId"));
        return PageResponse.from(pruebaRepository.findAllByActivaTrue(pageable), PruebaSummaryResponse::from);
    }

    public PruebaDocument obtenerActiva(String pruebaId) {
        return pruebaRepository.findByPruebaIdAndActivaTrue(pruebaId)
                .orElseThrow(() -> ApiException.notFound("Prueba no encontrada o sin versión activa: " + pruebaId));
    }

    public List<PruebaSummaryResponse> listarVersiones(String pruebaId) {
        List<PruebaDocument> versiones = pruebaRepository.findAllByPruebaIdOrderByVersionDesc(pruebaId);
        if (versiones.isEmpty()) {
            throw ApiException.notFound("Prueba no encontrada: " + pruebaId);
        }
        return versiones.stream().map(PruebaSummaryResponse::from).toList();
    }

    public PruebaDocument obtenerVersion(String pruebaId, int version) {
        return pruebaRepository.findByPruebaIdAndVersion(pruebaId, version)
                .orElseThrow(() -> ApiException.notFound("Versión " + version + " no encontrada para prueba: " + pruebaId));
    }

    public PruebaDocument crearNuevaVersion(String pruebaId, PruebaUpsertRequest request, String updatedBy) {
        validarPrueba(request);

        int nextVersion = pruebaRepository.findTopByPruebaIdOrderByVersionDesc(pruebaId)
                .map(doc -> doc.getVersion() + 1)
                .orElse(1);

        desactivarVersionesActivas(pruebaId);

        PruebaDocument nueva = PruebaDocument.builder()
                .id(pruebaId + "-v" + nextVersion)
                .pruebaId(pruebaId)
                .version(nextVersion)
                .activa(true)
                .path(request.path())
                .shortName(request.shortName().trim())
                .sidebarLabel(request.sidebarLabel())
                .title(request.title().trim())
                .subtitle(request.subtitle())
                .description(request.description())
                .ageLabel(request.ageLabel())
                .ageRange(request.ageRange())
                .details(request.details())
                .condiciones(request.condiciones())
                .escalaGlobal(request.escalaGlobal())
                .subescalas(request.subescalas())
                .items(request.items())
                .interpretacion(request.interpretacion())
                .configuracion(request.configuracion())
                .actualizadoEn(Instant.now())
                .actualizadoPor(updatedBy)
                .build();

        return pruebaRepository.save(nueva);
    }

    public PruebaDocument activarVersion(String pruebaId, int version, String updatedBy) {
        PruebaDocument target = obtenerVersion(pruebaId, version);
        if (target.isActiva()) {
            return target;
        }

        desactivarVersionesActivas(pruebaId);
        target.setActiva(true);
        target.setActualizadoEn(Instant.now());
        target.setActualizadoPor(updatedBy);
        return pruebaRepository.save(target);
    }

    private void desactivarVersionesActivas(String pruebaId) {
        List<PruebaDocument> versiones = pruebaRepository.findAllByPruebaIdOrderByVersionDesc(pruebaId);
        List<PruebaDocument> activas = versiones.stream().filter(PruebaDocument::isActiva).toList();
        if (!activas.isEmpty()) {
            activas.forEach(doc -> doc.setActiva(false));
            pruebaRepository.saveAll(activas);
        }
    }

    private void validarPrueba(PruebaUpsertRequest request) {
        List<PruebaDocument.ItemPrueba> items = request.items();
        if (items == null || items.isEmpty()) {
            throw ApiException.badRequest("La prueba debe tener al menos un ítem");
        }

        boolean tieneEscalaGlobal = request.escalaGlobal() != null && request.escalaGlobal().size() >= 2;

        Set<String> subescalasValidas = request.subescalas() == null
                ? Set.of()
                : request.subescalas().stream()
                .map(PruebaDocument.Subescala::getCodigo)
                .collect(Collectors.toSet());

        Set<String> clavesUnicas = new HashSet<>();
        for (int i = 0; i < items.size(); i++) {
            PruebaDocument.ItemPrueba item = items.get(i);
            if (item.getNumero() == null || item.getNumero() <= 0) {
                throw ApiException.badRequest("El ítem en posición " + (i + 1) + " debe tener un número positivo");
            }
            if (item.getEnunciado() == null || item.getEnunciado().isBlank()) {
                throw ApiException.badRequest("El ítem #" + item.getNumero() + " debe tener un enunciado");
            }

            String clave = (item.getVariante() != null ? item.getVariante() + ":" : "") + item.getNumero();
            if (!clavesUnicas.add(clave)) {
                throw ApiException.badRequest("Ítem duplicado: " + clave);
            }

            boolean tieneOpcionesPropias = item.getOpciones() != null && item.getOpciones().size() >= 2;
            if (!tieneEscalaGlobal && !tieneOpcionesPropias) {
                throw ApiException.badRequest(
                        "El ítem #" + item.getNumero() + " requiere al menos 2 opciones (propias o en escalaGlobal)"
                );
            }

            if (item.getSubescala() != null && !item.getSubescala().isBlank()
                    && !subescalasValidas.isEmpty()
                    && !subescalasValidas.contains(item.getSubescala())) {
                throw ApiException.badRequest(
                        "La subescala '" + item.getSubescala() + "' del ítem #" + item.getNumero() + " no existe"
                );
            }
        }
    }
}
