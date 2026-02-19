package com.trafficManagement.repository;

import com.trafficManagement.model.TrafficHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TrafficHistoryRepository extends JpaRepository<TrafficHistoryEntity, UUID> {

    List<TrafficHistoryEntity> findByIntersection_IntersectionIdOrderByChangedAtDesc(UUID intersectionId);
}

