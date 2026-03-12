package com.example.architecture.project.application.query;

import com.example.architecture.project.domain.ProjectStatus;
import java.time.Instant;

public record ProjectSummary(
        Long projectId,
        String code,
        String name,
        ProjectStatus status,
        Instant startAt,
        int memberCount
) {
}
