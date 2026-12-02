package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "centro_notificaciones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CentroNotificaciones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long usuarioId;
    private String titulo;
    private String mensaje;
    private String tipoAlerta;
    private Integer leida;
    private LocalDate fechaEnvio;
    private LocalDate createdAt;
}
