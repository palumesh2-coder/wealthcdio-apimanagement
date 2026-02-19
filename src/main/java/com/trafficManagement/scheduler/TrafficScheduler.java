package com.trafficManagement.scheduler;

import com.trafficManagement.model.IntersectionEntity;
import com.trafficManagement.repository.IntersectionRepository;
import com.trafficManagement.service.TrafficManagementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import org.springframework.scheduling.annotation.Scheduled;


@Component
@RequiredArgsConstructor
@Slf4j
public class TrafficScheduler {

    private final IntersectionRepository intersectionRepository;
    private final TrafficManagementService trafficManagementService;

    // Runs every 10 seconds
    @Scheduled(fixedRate = 10000)
    public void autoCycleIntersections() {

        List<IntersectionEntity> activeIntersections =
                intersectionRepository.findByActiveTrue();

        if (activeIntersections.isEmpty()) {
            return;
        }

        log.info("Auto cycling {} intersections", activeIntersections.size());

        for (IntersectionEntity intersection : activeIntersections) {
            try {
                trafficManagementService
                        .moveToNextState(intersection.getIntersectionId());
            } catch (Exception ex) {
                log.error("Failed to cycle intersection {}",
                        intersection.getIntersectionId(), ex);
            }
        }
    }
}
