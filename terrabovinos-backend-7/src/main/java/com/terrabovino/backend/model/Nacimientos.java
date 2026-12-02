package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "nacimientos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Nacimientos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long partoId;
    private Long criaBovinoId;
    private String sexoCria;
    private BigDecimal pesoNacimientoKg;
    private String vigorCria;
    private String estadoCria;
    private LocalDate createdAt;
}
