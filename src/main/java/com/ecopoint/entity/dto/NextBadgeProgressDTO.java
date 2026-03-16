package com.ecopoint.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@Schema(description = "Progreso hacia la siguiente insignia")
public class NextBadgeProgressDTO {
    @Schema(description = "Codigo de la siguiente insignia", example = "RECICLADOR_PLATA")
    private String code;
    @Schema(description = "Nombre de la siguiente insignia", example = "Reciclador Plata")
    private String name;
    @Schema(description = "Descripcion de la siguiente insignia")
    private String description;
    @Schema(description = "Botellas necesarias para desbloquear", example = "100")
    private Integer requiredBottles;
    @Schema(description = "Botellas actuales del estudiante", example = "42")
    private Integer currentBottles;
    @Schema(description = "Botellas restantes para desbloquear", example = "58")
    private Integer remainingBottles;
    @Schema(description = "Porcentaje de avance", example = "42")
    private Integer progressPercentage;
    @Schema(description = "Imagen de la insignia en Base64")
    private String imageBase64;
}