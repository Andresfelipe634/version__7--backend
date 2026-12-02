package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "rotaciones_potrero")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RotacionesPotrero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long potreroId;
    private Long loteId;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalidaProgramada;
    private LocalDate fechaSalidaReal;
    private Integer diasOcupacion;
    private Integer diasDescansoRequeridos;
    private String estadoPastoEntrada;
    private String estadoPastoSalida;
    private Long responsableId;
    private LocalDate createdAt;
}
