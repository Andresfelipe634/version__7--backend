package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "destetes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Destetes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private Long madreId;
    private LocalDate fechaDestete;
    private BigDecimal pesoDesteteKg;
    private Integer edadMeses;
    private Long loteDestinoId;
    private String observaciones;
    private LocalDate createdAt;
}
