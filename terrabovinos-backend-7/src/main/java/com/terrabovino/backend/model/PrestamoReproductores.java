package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "prestamo_reproductores")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrestamoReproductores {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long toroId;
    private String modalidadPrestamo;
    private Integer numeroHembrasAprox;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String guiaMovilizacion;
    private String condicionesAcordadas;
    private LocalDate createdAt;
}
