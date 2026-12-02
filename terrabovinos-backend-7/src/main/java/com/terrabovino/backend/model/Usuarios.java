package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "usuarios")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Usuarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombreCompleto;
    private String correo;
    private String documentoIdentidad;
    private String telefono;
    private Long rolId;
    private Long fincaId;
    private String estado;
    private String passwordHash;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
