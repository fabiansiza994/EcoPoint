package com.ecopoint.entity.dto;

import com.ecopoint.entity.enums.MaterialType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BottleDepositRequestDTO {
    @NotBlank
    private String identification;

    @NotNull
    private MaterialType materialType;

    @NotNull
    @Min(1)
    private Integer bottleCount;

    private Boolean anonymousDeposit;
    private String deviceId;
}