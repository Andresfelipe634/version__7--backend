package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "registro_gastos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistroGastos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private String concepto;
    private String categoria;
    private LocalDate fechaGasto;
    private BigDecimal monto;
    private Long proveedorId;
    private String metodoPago;
    private String referenciaComprobante;
    private String observaciones;
    private LocalDate createdAt;
}
