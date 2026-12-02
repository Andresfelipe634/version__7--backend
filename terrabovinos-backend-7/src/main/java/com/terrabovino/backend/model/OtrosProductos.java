package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "otros_productos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OtrosProductos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private String productoNombre;
    private LocalDate fechaRecoleccion;
    private BigDecimal cantidad;
    private String unidadMedida;
    private String destinoUso;
    private String observaciones;
    private LocalDate createdAt;
}
