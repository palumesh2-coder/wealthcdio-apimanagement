package com.trafficManagement.DTO;

import com.trafficManagement.model.Direction;
import com.trafficManagement.model.LightColor;

import java.time.LocalDateTime;

public record TrafficHistoryResponse(Direction direction,
                                     LightColor color,
                                     LocalDateTime changedAt) {
}
