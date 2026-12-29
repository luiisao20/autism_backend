package com.example.demo.pruebas.dto;

import com.example.demo.pruebas.document.PruebaDocument;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;
import java.util.Map;

public record PruebaUpsertRequest(
        String path,

        @NotBlank(message = "El nombre corto es obligatorio")
        String shortName,

        String sidebarLabel,

        @NotBlank(message = "El título es obligatorio")
        String title,

        String subtitle,
        String description,
        String ageLabel,
        PruebaDocument.AgeRange ageRange,
        List<String> details,
        List<PruebaDocument.ReglaCondicion> condiciones,
        List<PruebaDocument.OpcionRespuesta> escalaGlobal,
        List<PruebaDocument.Subescala> subescalas,

        @NotEmpty(message = "La prueba debe contener al menos un ítem")
        List<PruebaDocument.ItemPrueba> items,

        PruebaDocument.Interpretacion interpretacion,
        Map<String, Object> configuracion
) {}
