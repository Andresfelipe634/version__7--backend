package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "pesajes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Pesajes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private LocalDate fechaPesaje;
    private BigDecimal pesoKg;
    private BigDecimal gananciaDiariaKg;
    private BigDecimal condicionCorporal;
    private Long responsableId;
    private String observaciones;
    private LocalDate createdAt;
}
