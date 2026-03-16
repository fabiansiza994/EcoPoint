package com.ecopoint.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@Schema(description = "Respuesta de un deposito procesado")
public class BottleDepositResponseDTO {
    @Schema(description = "Nombre del estudiante", example = "Ana Perez")
    private String studentName;
    @Schema(description = "Identificacion del estudiante", example = "10001234")
    private String identification;
    @Schema(description = "Material reciclado", example = "PLASTIC")
    private String materialType;
    @Schema(description = "Cantidad de botellas depositadas", example = "5")
    private Integer bottleCount;
    @Schema(description = "Puntos ganados en este deposito", example = "50")
    private Integer earnedPoints;
    @Schema(description = "Puntos totales acumulados", example = "240")
    private Integer totalPoints;
    @Schema(description = "Botellas totales acumuladas", example = "42")
    private Integer totalBottles;
    @Schema(description = "Mensaje de confirmacion", example = "Deposito registrado exitosamente")
    private String message;
}
