package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.RegistroIngresos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroIngresosRepository extends JpaRepository<RegistroIngresos, Long> {
}
