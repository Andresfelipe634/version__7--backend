package com.terrabovino.backend.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;
import java.math.BigDecimal;

@Data
public class BovinoRequestDTO {
    @NotNull(message = "La finca es obligatoria")
    private Long fincaId;
    private Long loteId;
    private Long potreroId;

    @NotBlank(message = "El número de arete es obligatorio")
    private String numeroArete;

    private String nombre;
    private String sexo;
    private String raza;
    private LocalDate fechaNacimiento;
    private BigDecimal pesoNacimientoKg;
    private String proposito;
    private String estadoSalud;
    private String estadoProductivo;
    private String fotoUrl;
    private String observaciones;
}
