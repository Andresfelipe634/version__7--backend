package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "potreros")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Potreros {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private String nombre;
    private String codigoPotrero;
    private BigDecimal areaHectareas;
    private String tipoPasto;
    private Integer capacidadBovinos;
    private String estado;
    private String observaciones;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
