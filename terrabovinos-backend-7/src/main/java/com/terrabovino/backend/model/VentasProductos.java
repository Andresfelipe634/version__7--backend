package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "ventas_productos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VentasProductos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long clienteId;
    private String producto;
    private LocalDate fechaVenta;
    private BigDecimal cantidad;
    private String unidadMedida;
    private BigDecimal precioUnitario;
    private BigDecimal totalFacturado;
    private String estadoPago;
    private LocalDate createdAt;
}
