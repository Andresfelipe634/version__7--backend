package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "consumo_agua")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConsumoAgua {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private Long potreroId;
    private Long loteId;
    private LocalDate fechaRegistro;
    private BigDecimal lecturaMedidorM3;
    private BigDecimal consumoDiarioLitros;
    private String calidadAgua;
    private String observaciones;
    private LocalDate createdAt;
}
