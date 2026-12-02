package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "mortalidad")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Mortalidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bovinoId;
    private LocalDate fechaMuerte;
    private String causaPrincipal;
    private String diagnosticoVeterinario;
    private String actaDisposicionUrl;
    private Long responsableId;
    private String observaciones;
    private LocalDate createdAt;
}
