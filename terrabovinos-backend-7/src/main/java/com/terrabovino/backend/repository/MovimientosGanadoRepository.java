package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.MovimientosGanado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovimientosGanadoRepository extends JpaRepository<MovimientosGanado, Long> {
}
