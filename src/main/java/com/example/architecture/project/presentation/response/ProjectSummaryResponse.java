package com.example.architecture.project.presentation.response;

import com.example.architecture.project.domain.ProjectStatus;
import java.time.Instant;

public record ProjectSummaryResponse(
        Long id,
        String code,
        String name,
        ProjectStatus status,
        Instant startAt,
        int memberCount
) {
}
