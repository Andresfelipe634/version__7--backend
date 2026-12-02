package com.terrabovino.backend.model;

import lombok.*;
import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
@Table(name = "gestion_documentos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GestionDocumentos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fincaId;
    private String tituloDocumento;
    private String categoria;
    private String archivoUrl;
    private LocalDate fechaCarga;
    private Long subidoPorId;
}
