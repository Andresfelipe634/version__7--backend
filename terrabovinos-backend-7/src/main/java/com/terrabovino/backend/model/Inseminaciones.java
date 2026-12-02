package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "inseminaciones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Inseminaciones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long hembraId;
    private String codigoPajillaToro;
    private String razaToro;
    private LocalDate fechaInseminacion;
    private Long tecnicoInseminadorId;
    private String observaciones;
    private LocalDate createdAt;
}
