package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "auditoria_sistema")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditoriaSistema {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long usuarioId;
    private LocalDate fechaHora;
    private String evento;
    private String modulo;
    private String origenIp;
    private String detalles;
}
