package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "ventas_ganado")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VentasGanado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long clienteId;
    private LocalDate fechaSalida;
    private Integer cantidadCabezas;
    private BigDecimal pesoBasculaKg;
    private BigDecimal precioPactadoKg;
    private BigDecimal valorTotalLiquidado;
    private String guiaSanitariaIca;
    private String estadoPago;
    private Long vendedorId;
    private LocalDate createdAt;
}
