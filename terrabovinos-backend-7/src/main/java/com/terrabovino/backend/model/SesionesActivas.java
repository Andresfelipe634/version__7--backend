package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "sesiones_activas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SesionesActivas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long usuarioId;
    private String ipOrigen;
    private String dispositivoNavegador;
    private LocalDate fechaInicioSesion;
    private LocalDate ultimaActividad;
    private String estadoSesion;
}
