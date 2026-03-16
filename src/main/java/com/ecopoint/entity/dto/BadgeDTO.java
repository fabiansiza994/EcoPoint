package com.ecopoint.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@Schema(description = "Insignia resumida en respuestas de perfil")
public class BadgeDTO {
    @Schema(description = "Codigo de la insignia", example = "RECICLADOR_BRONCE")
    private String code;
    @Schema(description = "Nombre de la insignia", example = "Reciclador Bronce")
    private String name;
    @Schema(description = "Descripcion de la insignia")
    private String description;
    @Schema(description = "Imagen en Base64")
    private String imageBase64;
}
