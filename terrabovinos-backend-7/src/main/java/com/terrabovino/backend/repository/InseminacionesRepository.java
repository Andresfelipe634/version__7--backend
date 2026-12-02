package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Inseminaciones;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InseminacionesRepository extends JpaRepository<Inseminaciones, Long> {
}
