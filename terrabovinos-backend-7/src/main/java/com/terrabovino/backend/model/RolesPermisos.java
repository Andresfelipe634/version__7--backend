package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "roles_permisos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RolesPermisos {
    private Long rolId;
    private Long permisoId;
    private Integer consultar;
    private Integer registrar;
    private Integer editar;
    private Integer aprobarExportar;
}
