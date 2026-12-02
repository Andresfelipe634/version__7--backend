package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "solicitudes_servicio")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudesServicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private Long servicioId;
    private Long loteId;
    private String prioridad;
    private LocalDate fechaSolicitada;
    private String franjaHoraria;
    private Long profesionalAsignadoId;
    private String estadoSolicitud;
    private String notas;
    private LocalDate createdAt;
}
