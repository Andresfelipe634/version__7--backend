package com.terrabovino.backend.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
@Builder
public class FincaResponseDTO {
    private Long id;
    private String nombre;
    private String municipio;
    private BigDecimal areaHectareas;
    private String proposito;
    private String responsable;
    private String estado;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
