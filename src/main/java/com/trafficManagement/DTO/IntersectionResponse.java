package com.trafficManagement.DTO;

import com.trafficManagement.model.Direction;
import com.trafficManagement.model.LightColor;

import java.time.LocalDateTime;
import java.util.UUID;

public record IntersectionResponse(
        UUID intersectionId,
         String name,
         boolean active,
        Direction greenDirection,
        LightColor currentColor,
        LocalDateTime lastChangedAt
) {
}
