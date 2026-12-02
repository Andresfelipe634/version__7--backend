package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.ControlesVeterinarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ControlesVeterinariosRepository extends JpaRepository<ControlesVeterinarios, Long> {
}
