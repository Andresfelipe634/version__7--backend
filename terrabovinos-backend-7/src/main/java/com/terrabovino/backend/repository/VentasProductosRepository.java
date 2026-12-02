package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.VentasProductos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentasProductosRepository extends JpaRepository<VentasProductos, Long> {
}
