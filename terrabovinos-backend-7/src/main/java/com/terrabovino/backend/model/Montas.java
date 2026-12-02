package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "montas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Montas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long hembraId;
    private Long toroId;
    private LocalDate fechaMonta;
    private String tipoMonta;
    private Long responsableId;
    private String observaciones;
    private LocalDate createdAt;
}
