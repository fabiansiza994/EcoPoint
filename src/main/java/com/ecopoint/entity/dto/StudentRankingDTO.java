package com.ecopoint.entity.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class StudentRankingDTO {
    private String name;
    private String identification;
    private String major;
    private Integer totalPoints;
    private Integer totalBottles;
}