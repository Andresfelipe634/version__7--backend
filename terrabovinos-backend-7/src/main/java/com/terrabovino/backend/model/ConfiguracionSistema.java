package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "configuracion_sistema")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConfiguracionSistema {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private String nombreSistema;
    private String zonaHoraria;
    private String moneda;
    private String unidadPeso;
    private String unidadLeche;
    private String unidadArea;
    private Integer diasDescansoPotrero;
    private Integer diasGestacionEsperada;
    private Integer diasAlertaVencimiento;
    private Integer minutosInactividadSesion;
    private Integer alertaRetiroMedicamento;
    private Integer copiasSeguridadAuto;
    private LocalDate updatedAt;
}
