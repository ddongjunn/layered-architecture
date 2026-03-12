package com.example.architecture.project.domain;

import java.time.Instant;

public record Project(
        Long id,
        String code,
        String name,
        ProjectStatus status,
        Instant startAt
) {
}
