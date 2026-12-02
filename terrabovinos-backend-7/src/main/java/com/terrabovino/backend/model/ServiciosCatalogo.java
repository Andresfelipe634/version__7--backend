package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "servicios_catalogo")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiciosCatalogo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombreServicio;
    private String categoriaArea;
    private String descripcion;
    private BigDecimal tarifaEstimada;
    private Integer disponibilidad;
    private LocalDate createdAt;
}
