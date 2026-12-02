package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "produccion_carne")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProduccionCarne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private Long loteId;
    private LocalDate fechaEvaluacion;
    private BigDecimal pesoActualKg;
    private BigDecimal pesoObjetivoKg;
    private BigDecimal gananciaMediaDiariaG;
    private BigDecimal rendimientoCanalEstimadoPct;
    private LocalDate createdAt;
}
