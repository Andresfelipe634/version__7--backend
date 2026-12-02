package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "control_fertilidad")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ControlFertilidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long hembraId;
    private LocalDate fechaEvaluacion;
    private String condicionUterina;
    private String estadoOvario;
    private Integer aptaReproduccion;
    private Long veterinarioId;
    private LocalDate createdAt;
}
