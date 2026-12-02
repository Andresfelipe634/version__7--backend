package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "registro_ingresos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistroIngresos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private String concepto;
    private String categoria;
    private LocalDate fechaIngreso;
    private BigDecimal monto;
    private String metodoPago;
    private String referenciaComprobante;
    private String observaciones;
    private LocalDate createdAt;
}
