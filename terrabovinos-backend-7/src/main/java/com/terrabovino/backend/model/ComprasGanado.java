package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "compras_ganado")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComprasGanado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long proveedorId;
    private LocalDate fechaCompra;
    private Integer cantidadCabezas;
    private BigDecimal pesoTotalKg;
    private BigDecimal precioPorKg;
    private BigDecimal valorTotal;
    private String guiaSanitariaIca;
    private Long compradorId;
    private LocalDate createdAt;
}
