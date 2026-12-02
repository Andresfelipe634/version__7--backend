package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "mantenimiento_equipos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MantenimientoEquipos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long equipoId;
    private String tipoMantenimiento;
    private LocalDate fechaMantenimiento;
    private String descripcionTrabajo;
    private BigDecimal costoMantenimiento;
    private String tecnicoResponsable;
    private LocalDate createdAt;
}
