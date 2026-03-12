package com.example.architecture.resource.application.command;

import java.time.Instant;

public record CreateResourceRequestCommand(
        Long projectId,
        Long requesterId,
        String resourceType,
        int quantity,
        Instant neededAt
) {
}
