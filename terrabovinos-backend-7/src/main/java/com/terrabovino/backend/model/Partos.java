package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "partos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Partos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long hembraId;
    private LocalDate fechaParto;
    private String tipoParto;
    private Integer numeroCrias;
    private String condicionMadre;
    private Integer asistenciaVeterinaria;
    private String observaciones;
    private LocalDate createdAt;
}
