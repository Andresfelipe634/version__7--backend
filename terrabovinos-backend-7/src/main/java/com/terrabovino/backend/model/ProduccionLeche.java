package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "produccion_leche")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProduccionLeche {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private LocalDate fechaOrdeno;
    private BigDecimal litrosManana;
    private BigDecimal litrosTarde;
    private BigDecimal litrosTotal;
    private BigDecimal grasaPorcentaje;
    private BigDecimal proteinaPorcentaje;
    private Integer conteoCelulasSomaticas;
    private Long responsableId;
    private LocalDate createdAt;
}
