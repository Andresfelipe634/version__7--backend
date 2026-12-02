package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "clientes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Clientes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombreRazonSocial;
    private String nitCedula;
    private String telefono;
    private String correo;
    private String direccion;
    private String municipio;
    private String tipoCliente;
    private LocalDate createdAt;
}
