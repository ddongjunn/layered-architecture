package com.example.architecture.resource.domain;

import java.time.Instant;

public record ResourceRequest(
        Long id,
        Long projectId,
        Long requesterId,
        String resourceType,
        int quantity,
        Instant neededAt,
        ResourceRequestStatus status
) {
}
