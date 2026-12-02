package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Vacunaciones;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VacunacionesRepository extends JpaRepository<Vacunaciones, Long> {
}
