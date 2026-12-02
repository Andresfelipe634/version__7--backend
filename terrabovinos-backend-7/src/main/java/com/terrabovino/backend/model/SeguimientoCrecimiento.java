package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "seguimiento_crecimiento")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SeguimientoCrecimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private LocalDate fechaEvaluacion;
    private BigDecimal alturaCruzCm;
    private BigDecimal perimetroToracicoCm;
    private BigDecimal pesoEstimadoKg;
    private Long evaluadorId;
    private LocalDate createdAt;
}
