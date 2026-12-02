package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "desparasitaciones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Desparasitaciones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private String producto;
    private BigDecimal dosisMl;
    private String viaAdministracion;
    private LocalDate fechaAplicacion;
    private LocalDate proximaFecha;
    private Long responsableId;
    private LocalDate createdAt;
}
