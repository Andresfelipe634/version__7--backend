package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "costos_veterinarios")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CostosVeterinarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private Long bovinoId;
    private String conceptoServicio;
    private Long veterinarioId;
    private LocalDate fechaServicio;
    private BigDecimal costoTotal;
    private String facturaNumero;
    private LocalDate createdAt;
}
