package com.trafficManagement.service;

import com.trafficManagement.DTO.IntersectionResponse;
import com.trafficManagement.config.exception.NotFoundException;
import com.trafficManagement.model.Direction;
import com.trafficManagement.model.IntersectionEntity;
import com.trafficManagement.model.LightColor;
import com.trafficManagement.model.TrafficHistoryEntity;
import com.trafficManagement.repository.IntersectionRepository;
import com.trafficManagement.repository.TrafficHistoryRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TrafficManagementServiceImpl implements TrafficManagementService{

    private final IntersectionRepository intersectionRepository;
    private final TrafficHistoryRepository historyRepository;


    // CREATE INTERSECTION
    @Override
    @Transactional
    public IntersectionResponse createIntersection(String name) {

        IntersectionEntity intersection = new IntersectionEntity();
        intersection.setName(name);
        intersection.setActive(true);
        intersection.setGreenDirection(Direction.NORTH_SOUTH);
        intersection.setCurrentColor(LightColor.GREEN);
        intersection.setLastChangedAt(LocalDateTime.now());

        TrafficHistoryEntity history = new TrafficHistoryEntity();
        history.setIntersection(intersection);
        history.setDirection(intersection.getGreenDirection());
        history.setColor(intersection.getCurrentColor());
        history.setChangedAt(LocalDateTime.now());

        intersection.getHistory().add(history);

        IntersectionEntity savedIntersection = intersectionRepository.save(intersection);

        return mapToResponse(savedIntersection);
    }


    // MOVE TO NEXT STATE
    @Override
    @Transactional
    public synchronized void moveToNextState(UUID intersectionId) {

        IntersectionEntity intersection = intersectionRepository.findById(intersectionId)
                .orElseThrow(() -> new NotFoundException("Intersection not found"));

        if (!intersection.isActive()) {
            return;
        }

        LightColor currentColor = intersection.getCurrentColor();
        Direction currentDirection = intersection.getGreenDirection();

        if (currentColor == LightColor.GREEN) {
            intersection.setCurrentColor(LightColor.YELLOW);
        } else if (currentColor == LightColor.YELLOW) {
            intersection.setCurrentColor(LightColor.RED);
        } else if (currentColor == LightColor.RED) {
            // Switch direction and turn GREEN
            Direction nextDirection = switchDirection(currentDirection);
            intersection.setGreenDirection(nextDirection);
            intersection.setCurrentColor(LightColor.GREEN);
        }

        intersection.setLastChangedAt(LocalDateTime.now());

        TrafficHistoryEntity history = new TrafficHistoryEntity();

        history.setIntersection(intersection);
        history.setDirection(intersection.getGreenDirection());
        history.setColor(intersection.getCurrentColor());
        history.setChangedAt(LocalDateTime.now());

        intersection.getHistory().add(history);

        intersectionRepository.save(intersection);
    }

    // PAUSE
    @Override
    @Transactional
    public void pause(UUID intersectionId) {

        IntersectionEntity intersection = intersectionRepository.findById(intersectionId)
                .orElseThrow(() -> new NotFoundException("Intersection not found"));

        intersection.setActive(false);
        intersectionRepository.save(intersection);
    }

    // RESUME
    @Override
    @Transactional
    public void resume(UUID intersectionId) {

        IntersectionEntity intersection = intersectionRepository.findById(intersectionId)
                .orElseThrow(() -> new NotFoundException("Intersection not found"));

        intersection.setActive(true);
        intersectionRepository.save(intersection);
    }

    // GET STATE
    @Transactional(readOnly = true)
    public IntersectionResponse getIntersection(UUID intersectionId) {

        return intersectionRepository.findById(intersectionId)
                .map(this::mapToResponse)
                .orElseThrow(() -> new NotFoundException("Intersection not found"));
    }

    // GET HISTORY
    @Override
    @Transactional(readOnly = true)
    public List<TrafficHistoryEntity> getHistory(UUID intersectionId) {
        return historyRepository.findByIntersection_IntersectionIdOrderByChangedAtDesc(intersectionId);
    }

    // PRIVATE HELPERS
    private Direction switchDirection(Direction current) {
        return current == Direction.NORTH_SOUTH
                ? Direction.EAST_WEST
                : Direction.NORTH_SOUTH;
    }

    // Map the Response
    private IntersectionResponse mapToResponse(IntersectionEntity intersection) {
        return new IntersectionResponse(
                intersection.getIntersectionId(),
                intersection.getName(),
                intersection.isActive(),
                intersection.getGreenDirection(),
                intersection.getCurrentColor(),
                intersection.getLastChangedAt()
                );
    }
}
