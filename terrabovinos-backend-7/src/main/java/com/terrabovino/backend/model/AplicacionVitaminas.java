package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "aplicacion_vitaminas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AplicacionVitaminas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private String productoVitamina;
    private BigDecimal dosisMl;
    private LocalDate fechaAplicacion;
    private Long responsableId;
    private LocalDate createdAt;
}
