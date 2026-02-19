package com.trafficManagement.DTO;

import jakarta.validation.constraints.NotBlank;

public record CreateIntersectionRequest(@NotBlank(message = "Name must not be blank")
                                               String name) {
}
