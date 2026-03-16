package com.ecopoint.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@Schema(description = "Respuesta cuando un dispositivo esta en periodo de espera para registrar un nuevo deposito")
public class DepositCooldownResponseDTO {

    @Schema(description = "Detalle del error", example = "Debes esperar antes de registrar otro deposito")
    private String message;
    @Schema(description = "Segundos restantes para volver a intentar", example = "8")
    private long remainingSeconds;
}