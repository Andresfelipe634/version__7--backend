package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "condiciones_climaticas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CondicionesClimaticas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private LocalDate fechaRegistro;
    private BigDecimal temperaturaC;
    private BigDecimal precipitacionMm;
    private BigDecimal humedadRelativaPct;
    private BigDecimal velocidadVientoKmh;
    private String observaciones;
    private LocalDate createdAt;
}
