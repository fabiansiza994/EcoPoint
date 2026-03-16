package com.ecopoint.entity.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class BottleDepositResponseDTO {
    private String studentName;
    private String identification;
    private String materialType;
    private Integer bottleCount;
    private Integer earnedPoints;
    private Integer totalPoints;
    private Integer totalBottles;
    private String message;
}
