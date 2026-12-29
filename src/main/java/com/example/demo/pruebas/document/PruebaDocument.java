package com.example.demo.pruebas.document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Document(collection = "pruebas")
@CompoundIndexes({
        @CompoundIndex(name = "idx_prueba_version_unique", def = "{'pruebaId': 1, 'version': 1}", unique = true),
        @CompoundIndex(name = "idx_prueba_activa", def = "{'pruebaId': 1, 'activa': 1}")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PruebaDocument {

    @Id
    private String id;

    private String pruebaId;
    private int version;
    private boolean activa;

    private String path;
    private String shortName;
    private String sidebarLabel;
    private String title;
    private String subtitle;
    private String description;
    private String ageLabel;
    private AgeRange ageRange;
    private List<String> details;

    private List<ReglaCondicion> condiciones;
    private List<OpcionRespuesta> escalaGlobal;
    private List<Subescala> subescalas;
    private List<ItemPrueba> items;
    private Interpretacion interpretacion;
    private Map<String, Object> configuracion;

    private Instant actualizadoEn;
    private String actualizadoPor;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class AgeRange {
        private Integer min;
        private Integer max;
        private String unit;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ReglaCondicion {
        private String id;
        private String tipo;
        private String descripcion;
        private CondicionNodo si;
        private Map<String, Object> entonces;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CondicionNodo {
        private List<CondicionNodo> todas;
        private List<CondicionNodo> alguna;
        private CondicionNodo no;
        private String campo;
        private String op;
        private Object valor;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class OpcionRespuesta {
        private Object valor;
        private String etiqueta;
        private String descripcion;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Subescala {
        private String codigo;
        private String nombre;
        private String descripcion;
        private Map<String, Object> metadata;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ItemPrueba {
        private Integer numero;
        private String enunciado;
        private String subescala;
        private Boolean invertido;
        private String modulo;
        private String variante;
        private List<OpcionRespuesta> opciones;
        private Map<String, Object> metadata;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Interpretacion {
        private Double puntoCorte;
        private Map<String, Object> cortes;
        private List<Map<String, Object>> niveles;
    }
}
