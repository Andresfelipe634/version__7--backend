package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "registro_alimentacion")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistroAlimentacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private Long loteId;
    private Long potreroId;
    private Long insumoId;
    private LocalDate fechaSuministro;
    private BigDecimal cantidadSuministrada;
    private String unidadMedida;
    private BigDecimal costoTotal;
    private Long responsableId;
    private String observaciones;
    private LocalDate createdAt;
}
