package com.ecopoint.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@Schema(description = "Registro del ranking de estudiantes")
public class StudentRankingDTO {
    @Schema(description = "Nombre del estudiante", example = "Ana Perez")
    private String name;
    @Schema(description = "Identificacion del estudiante", example = "10001234")
    private String identification;
    @Schema(description = "Programa academico", example = "Ingenieria de Sistemas")
    private String major;
    @Schema(description = "Puntaje acumulado", example = "240")
    private Integer totalPoints;
    @Schema(description = "Botellas recicladas acumuladas", example = "42")
    private Integer totalBottles;
}