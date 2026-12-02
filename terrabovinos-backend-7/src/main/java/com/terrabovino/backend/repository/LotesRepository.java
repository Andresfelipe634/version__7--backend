package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Lotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LotesRepository extends JpaRepository<Lotes, Long> {
}
