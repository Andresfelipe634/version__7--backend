package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tratamientos_medicos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TratamientosMedicos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private String diagnostico;
    private Long insumoMedicamentoId;
    private String dosis;
    private Integer duracionDias;
    private LocalDate fechaInicio;
    private Integer diasRetiroLeche;
    private Integer diasRetiroCarne;
    private Long veterinarioId;
    private String observaciones;
    private LocalDate createdAt;
}
