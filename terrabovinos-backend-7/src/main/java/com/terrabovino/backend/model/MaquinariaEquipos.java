package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "maquinaria_equipos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaquinariaEquipos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private String nombreEquipo;
    private String marcaModelo;
    private String numeroSerie;
    private LocalDate fechaAdquisicion;
    private String estadoOperativo;
    private LocalDate createdAt;
}
