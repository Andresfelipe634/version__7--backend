package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "gestaciones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Gestaciones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long hembraId;
    private LocalDate fechaConfirmacion;
    private String metodoDiagnostico;
    private Integer diasGestacionEstimados;
    private LocalDate fechaProbableParto;
    private Long veterinarioId;
    private String estadoGestacion;
    private LocalDate createdAt;
}
