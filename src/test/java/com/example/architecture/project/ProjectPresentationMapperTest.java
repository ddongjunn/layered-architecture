package com.example.architecture.project;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.architecture.project.application.command.CreateProjectCommand;
import com.example.architecture.project.presentation.mapper.ProjectPresentationMapper;
import com.example.architecture.project.presentation.request.CreateProjectRequest;
import java.time.Instant;
import org.junit.jupiter.api.Test;

class ProjectPresentationMapperTest {

    private final ProjectPresentationMapper mapper = new ProjectPresentationMapper();

    @Test
    void createRequestToCommand() {
        CreateProjectRequest request = new CreateProjectRequest("PRJ-001", "인프라 개선", Instant.parse("2026-03-20T00:00:00Z"));

        CreateProjectCommand command = mapper.toCommand(request);

        assertThat(command.code()).isEqualTo("PRJ-001");
        assertThat(command.name()).isEqualTo("인프라 개선");
    }
}
