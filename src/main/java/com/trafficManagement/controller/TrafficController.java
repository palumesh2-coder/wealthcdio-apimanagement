package com.trafficManagement.controller;

import com.trafficManagement.DTO.CreateIntersectionRequest;
import com.trafficManagement.DTO.TrafficHistoryResponse;
import com.trafficManagement.DTO.IntersectionResponse;
import com.trafficManagement.model.TrafficHistoryEntity;
import com.trafficManagement.service.TrafficManagementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/intersections")
@RequiredArgsConstructor
public class TrafficController {

    private final TrafficManagementService service;

    @PostMapping
    public ResponseEntity<IntersectionResponse> create(
            @Valid @RequestBody CreateIntersectionRequest request) {

        IntersectionResponse response =
                service.createIntersection(request.name());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<IntersectionResponse> get(@PathVariable UUID id) {

        IntersectionResponse response = service.getIntersection(id);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/{id}/pause")
    public ResponseEntity<Void> pause(@PathVariable UUID id) {
        service.pause(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/resume")
    public ResponseEntity<Void> resume(@PathVariable UUID id) {
        service.resume(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/next")
    public ResponseEntity<Void> next(@PathVariable UUID id) {
        service.moveToNextState(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/history")
    public ResponseEntity<List<TrafficHistoryResponse>> history(
            @PathVariable UUID id) {

        List<TrafficHistoryEntity> history =
                service.getHistory(id);

        List<TrafficHistoryResponse> response =
                history.stream()
                        .map(h -> new TrafficHistoryResponse(
                                h.getDirection(),
                               h.getColor(),
                                h.getChangedAt()))
                        .collect(Collectors.toList());

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
