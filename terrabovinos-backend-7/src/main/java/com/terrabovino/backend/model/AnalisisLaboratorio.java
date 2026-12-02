package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "analisis_laboratorio")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalisisLaboratorio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private String tipoAnalisis;
    private LocalDate fechaMuestreo;
    private String laboratorioNombre;
    private String resultadoDiagnostico;
    private String archivoResultadoUrl;
    private LocalDate createdAt;
}
