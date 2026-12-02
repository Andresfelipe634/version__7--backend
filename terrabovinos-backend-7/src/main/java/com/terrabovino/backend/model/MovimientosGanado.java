package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "movimientos_ganado")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovimientosGanado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private String tipoMovimiento;
    private Long potreroOrigenId;
    private Long potreroDestinoId;
    private Long loteOrigenId;
    private Long loteDestinoId;
    private LocalDate fechaMovimiento;
    private String motivo;
    private Long responsableId;
    private LocalDate createdAt;
}
