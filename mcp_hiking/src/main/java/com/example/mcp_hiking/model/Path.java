package com.example.mcp_hiking.model;

public record Path(
        String geometry,
        Object pois,
        Long id,
        String name,
        boolean hasSafetyGear,
        boolean hasClosedSections,
        boolean multiDay,
        boolean detour,
        String introduction,
        String subtitle,
        Integer difficulty,
        Double distance,
        Double cumulativeElevationGain,
        Double cumulativeElevationLoss,
        Double elevationMax,
        Double elevationMin,
        Integer duration,
        Integer durationReverse,
        String coverImage,
        String logo,
        Integer trailType,
        String externalLink
) {
}