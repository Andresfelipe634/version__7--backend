package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.ServiciosCatalogo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiciosCatalogoRepository extends JpaRepository<ServiciosCatalogo, Long> {
}
