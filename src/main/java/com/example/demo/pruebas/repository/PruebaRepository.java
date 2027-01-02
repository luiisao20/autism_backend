package com.example.demo.pruebas.repository;

import com.example.demo.pruebas.document.PruebaDocument;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface PruebaRepository extends MongoRepository<PruebaDocument, String> {
    Page<PruebaDocument> findAllByActivaTrue(Pageable pageable);
    Optional<PruebaDocument> findByPruebaIdAndActivaTrue(String pruebaId);
    List<PruebaDocument> findAllByPruebaIdOrderByVersionDesc(String pruebaId);
    Optional<PruebaDocument> findByPruebaIdAndVersion(String pruebaId, int version);
    Optional<PruebaDocument> findTopByPruebaIdOrderByVersionDesc(String pruebaId);
    boolean existsByPruebaId(String pruebaId);
}
