package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "cuarentena")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cuarentena {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private LocalDate fechaIngreso;
    private LocalDate fechaSalidaPrevista;
    private LocalDate fechaSalidaReal;
    private String motivoCuarentena;
    private String estadoSanitario;
    private Long responsableId;
    private LocalDate createdAt;
}
