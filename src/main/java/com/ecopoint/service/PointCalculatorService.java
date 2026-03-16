package com.ecopoint.service;

import com.ecopoint.config.EcoPointProperties;
import com.ecopoint.entity.enums.MaterialType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PointCalculatorService {

    private final EcoPointProperties ecoPointProperties;

    public int calculatePoints(MaterialType materialType, int bottleCount) {
        int pointsPerBottle = getPointsPerBottle(materialType);
        return pointsPerBottle * bottleCount;
    }

    private int getPointsPerBottle(MaterialType materialType) {
        switch (materialType) {
            case PLASTIC:
                return ecoPointProperties.getPoints().getPlastic();
            case GLASS:
                return ecoPointProperties.getPoints().getGlass();
            case ALUMINUM:
                return ecoPointProperties.getPoints().getAluminum();
            default:
                throw new IllegalArgumentException("Unsupported material type: " + materialType);
        }
    }
}