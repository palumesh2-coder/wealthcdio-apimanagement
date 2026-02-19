package com.trafficManagement.service;

import com.trafficManagement.DTO.IntersectionResponse;
import com.trafficManagement.model.IntersectionEntity;
import com.trafficManagement.model.TrafficHistoryEntity;

import java.util.List;
import java.util.UUID;

public interface TrafficManagementService {

    public IntersectionResponse createIntersection(String name);
    public void moveToNextState(UUID intersectionId);
    public void pause(UUID intersectionId);
    public void resume(UUID intersectionId);
    public IntersectionResponse getIntersection(UUID intersectionId);
    public List<TrafficHistoryEntity> getHistory(UUID intersectionId);
}
