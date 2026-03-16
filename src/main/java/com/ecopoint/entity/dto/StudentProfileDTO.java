package com.ecopoint.entity.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class StudentProfileDTO {
    private String name;
    private String identification;
    private String major;

    private Integer totalPoints;
    private Integer totalBottles;

    private List<BadgeDTO> badges;
    private NextBadgeProgressDTO nextBadgeProgress;
}
