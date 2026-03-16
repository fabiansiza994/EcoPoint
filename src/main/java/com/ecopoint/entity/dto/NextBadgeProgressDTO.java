package com.ecopoint.entity.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class NextBadgeProgressDTO {
    private String code;
    private String name;
    private String description;
    private Integer requiredBottles;
    private Integer currentBottles;
    private Integer remainingBottles;
    private Integer progressPercentage;
    private String imageBase64;
}