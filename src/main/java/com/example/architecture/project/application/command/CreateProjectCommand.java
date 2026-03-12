package com.example.architecture.project.application.command;

import java.time.Instant;

public record CreateProjectCommand(
        String code,
        String name,
        Instant startAt
) {
}
