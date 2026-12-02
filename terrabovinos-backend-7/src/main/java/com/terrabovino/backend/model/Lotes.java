package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "lotes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Lotes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private String nombre;
    private String codigoLote;
    private String categoria;
    private String observaciones;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
