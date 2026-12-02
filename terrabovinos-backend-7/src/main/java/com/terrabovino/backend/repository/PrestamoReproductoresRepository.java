package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.PrestamoReproductores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrestamoReproductoresRepository extends JpaRepository<PrestamoReproductores, Long> {
}
