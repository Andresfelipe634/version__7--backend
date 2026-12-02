package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.CostosVeterinarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CostosVeterinariosRepository extends JpaRepository<CostosVeterinarios, Long> {
}
