package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "vacunaciones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Vacunaciones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private String biologicoVacuna;
    private String loteVacuna;
    private BigDecimal dosisMl;
    private LocalDate fechaAplicacion;
    private LocalDate fechaRefuerzo;
    private Long responsableId;
    private String observaciones;
    private LocalDate createdAt;
}
