package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.RolesPermisos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RolesPermisosRepository extends JpaRepository<RolesPermisos, Long> {
}
