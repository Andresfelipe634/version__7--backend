package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "controles_veterinarios")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ControlesVeterinarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private LocalDate fechaControl;
    private String tipoControl;
    private String hallazgosClinicos;
    private String recomendaciones;
    private Long veterinarioId;
    private LocalDate createdAt;
}
