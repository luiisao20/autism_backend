package com.example.demo.pruebas.dto;

import com.example.demo.pruebas.document.PruebaDocument;

import java.time.Instant;
import java.util.List;

public record PruebaSummaryResponse(
        String id,
        String pruebaId,
        int version,
        boolean activa,
        String path,
        String shortName,
        String sidebarLabel,
        String title,
        String subtitle,
        String description,
        String ageLabel,
        PruebaDocument.AgeRange ageRange,
        List<String> details,
        int totalItems,
        Instant actualizadoEn,
        String actualizadoPor
) {
    public static PruebaSummaryResponse from(PruebaDocument doc) {
        return new PruebaSummaryResponse(
                doc.getId(),
                doc.getPruebaId(),
                doc.getVersion(),
                doc.isActiva(),
                doc.getPath(),
                doc.getShortName(),
                doc.getSidebarLabel(),
                doc.getTitle(),
                doc.getSubtitle(),
                doc.getDescription(),
                doc.getAgeLabel(),
                doc.getAgeRange(),
                doc.getDetails(),
                doc.getItems() != null ? doc.getItems().size() : 0,
                doc.getActualizadoEn(),
                doc.getActualizadoPor()
        );
    }
}
