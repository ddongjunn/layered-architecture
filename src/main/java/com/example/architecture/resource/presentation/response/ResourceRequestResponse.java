package com.example.architecture.resource.presentation.response;

import com.example.architecture.resource.domain.ResourceRequestStatus;
import java.time.Instant;

public record ResourceRequestResponse(
        Long id,
        Long projectId,
        Long requesterId,
        String resourceType,
        int quantity,
        Instant neededAt,
        ResourceRequestStatus status
) {
}
