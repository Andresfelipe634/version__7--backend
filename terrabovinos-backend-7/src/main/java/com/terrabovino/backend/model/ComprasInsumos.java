package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "compras_insumos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComprasInsumos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long proveedorId;
    private Long insumoId;
    private LocalDate fechaCompra;
    private BigDecimal cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal costoTotal;
    private String numeroFactura;
    private LocalDate createdAt;
}
