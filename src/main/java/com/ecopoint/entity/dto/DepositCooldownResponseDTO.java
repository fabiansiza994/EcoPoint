package com.ecopoint.entity.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class DepositCooldownResponseDTO {

    private String message;
    private long remainingSeconds;
}