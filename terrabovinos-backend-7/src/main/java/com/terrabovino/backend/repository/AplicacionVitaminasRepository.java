package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.AplicacionVitaminas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AplicacionVitaminasRepository extends JpaRepository<AplicacionVitaminas, Long> {
}
