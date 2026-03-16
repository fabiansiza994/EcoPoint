package com.ecopoint.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@Schema(description = "Perfil consolidado de un estudiante")
public class StudentProfileDTO {
    @Schema(description = "Nombre completo del estudiante", example = "Ana Perez")
    private String name;
    @Schema(description = "Identificacion del estudiante", example = "10001234")
    private String identification;
    @Schema(description = "Programa academico", example = "Ingenieria de Sistemas")
    private String major;

    @Schema(description = "Total de puntos acumulados", example = "240")
    private Integer totalPoints;
    @Schema(description = "Total de botellas recicladas", example = "42")
    private Integer totalBottles;

    @Schema(description = "Insignias obtenidas por el estudiante")
    private List<BadgeDTO> badges;
    @Schema(description = "Progreso hacia la siguiente insignia")
    private NextBadgeProgressDTO nextBadgeProgress;
}
