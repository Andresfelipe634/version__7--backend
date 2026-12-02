package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Desparasitaciones;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DesparasitacionesRepository extends JpaRepository<Desparasitaciones, Long> {
}
