package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "certificados_sanitarios")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificadosSanitarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private String numeroCertificado;
    private String entidadEmisora;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private String finalidad;
    private LocalDate createdAt;
}
