package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "eventos_calendario")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventosCalendario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private String tipoEvento;
    private String titulo;
    private LocalDate fechaEvento;
    private Long bovinoId;
    private Long loteId;
    private Long responsableId;
    private String estadoRecordatorio;
    private LocalDate createdAt;
}
