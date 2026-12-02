package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "registro_enfermedades")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistroEnfermedades {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private String enfermedadNombre;
    private LocalDate fechaDeteccion;
    private String severidad;
    private Integer requiereAislamiento;
    private String signosClinicos;
    private Long reportadoPorId;
    private LocalDate createdAt;
}
