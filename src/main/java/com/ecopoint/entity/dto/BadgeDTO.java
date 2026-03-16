package com.ecopoint.entity.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class BadgeDTO {
    private String code;
    private String name;
    private String description;
    private String imageBase64;
}
