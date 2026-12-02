package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.ComprasInsumos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComprasInsumosRepository extends JpaRepository<ComprasInsumos, Long> {
}
