package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "copias_seguridad")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CopiasSeguridad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombreArchivo;
    private BigDecimal tamanoMb;
    private LocalDate fechaGeneracion;
    private String tipoCopia;
    private String estado;
    private LocalDate createdAt;
}
