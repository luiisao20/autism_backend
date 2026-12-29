package com.example.demo.pruebas.service;

import com.example.demo.pruebas.document.PruebaDocument;
import com.example.demo.pruebas.repository.PruebaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.time.Instant;

@Slf4j
@Component
@Order(2)
@RequiredArgsConstructor
public class PruebaSeeder implements CommandLineRunner {

    private final PruebaRepository pruebaRepository;
    private final ObjectMapper objectMapper;

    @Override
    public void run(String... args) throws Exception {
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources("classpath:seed/pruebas/*.json");

        int inserted = 0;
        for (Resource resource : resources) {
            try (InputStream is = resource.getInputStream()) {
                PruebaDocument doc = objectMapper.readValue(is, PruebaDocument.class);
                if (doc.getPruebaId() == null || pruebaRepository.existsByPruebaId(doc.getPruebaId())) {
                    continue;
                }
                if (doc.getActualizadoEn() == null) {
                    doc.setActualizadoEn(Instant.now());
                }
                if (doc.getActualizadoPor() == null) {
                    doc.setActualizadoPor("seed");
                }
                pruebaRepository.save(doc);
                inserted++;
            }
        }

        if (inserted > 0) {
            log.info("Seed de pruebas completado: {} pruebas insertadas en MongoDB.", inserted);
        } else {
            log.info("Seed de pruebas: todas las pruebas ya existen en MongoDB.");
        }
    }
}
