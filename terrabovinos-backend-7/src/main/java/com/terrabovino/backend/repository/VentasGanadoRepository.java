package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.VentasGanado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentasGanadoRepository extends JpaRepository<VentasGanado, Long> {
}
