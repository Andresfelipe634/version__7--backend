package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "actividades")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Actividades {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private String codigoIdentificador;
    private String titulo;
    private String categoria;
    private String prioridad;
    private LocalDate fechaProgramada;
    private LocalDate horaInicio;
    private LocalDate horaFin;
    private String ubicacion;
    private Long potreroId;
    private Long loteId;
    private Long responsableId;
    private String estado;
    private String observaciones;
    private LocalDate fechaCompletada;
    private LocalDate createdAt;
}
