package com.ecopoint.entity.dto;

import com.ecopoint.entity.enums.MaterialType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Solicitud para registrar un deposito de botellas")
public class BottleDepositRequestDTO {
    @NotBlank
    @Schema(description = "Identificacion del estudiante", example = "10001234")
    private String identification;

    @NotNull
    @Schema(description = "Tipo de material reciclado", example = "PLASTIC")
    private MaterialType materialType;

    @NotNull
    @Min(1)
    @Schema(description = "Cantidad de botellas depositadas", example = "5", minimum = "1")
    private Integer bottleCount;

    @Schema(description = "Indica si el deposito debe anonimizarse", example = "false")
    private Boolean anonymousDeposit;

    @Schema(description = "Identificador del dispositivo de deposito", example = "KIOSK-01")
    private String deviceId;
}