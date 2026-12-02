package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.GestionDocumentos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GestionDocumentosRepository extends JpaRepository<GestionDocumentos, Long> {
}
