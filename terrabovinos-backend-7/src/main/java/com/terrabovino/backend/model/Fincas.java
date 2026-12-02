package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "fincas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Fincas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String municipio;
    private BigDecimal areaHectareas;
    private String proposito;
    private String responsable;
    private String estado;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
