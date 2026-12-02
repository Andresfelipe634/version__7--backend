package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "bovinos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Bovinos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private Long loteId;
    private Long potreroId;
    private String numeroArete;
    private String nombre;
    private String sexo;
    private String raza;
    private LocalDate fechaNacimiento;
    private BigDecimal pesoNacimientoKg;
    private Long padreId;
    private Long madreId;
    private String proposito;
    private String estadoSalud;
    private String estadoProductivo;
    private String fotoUrl;
    private String observaciones;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
