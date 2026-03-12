package com.example.architecture.project.presentation.mapper;

import com.example.architecture.project.application.command.AssignProjectMemberCommand;
import com.example.architecture.project.application.command.CreateProjectCommand;
import com.example.architecture.project.application.query.ProjectSummary;
import com.example.architecture.project.domain.Project;
import com.example.architecture.project.presentation.request.AssignProjectMemberRequest;
import com.example.architecture.project.presentation.request.CreateProjectRequest;
import com.example.architecture.project.presentation.response.ProjectResponse;
import com.example.architecture.project.presentation.response.ProjectSummaryResponse;
import org.springframework.stereotype.Component;

@Component
public class ProjectPresentationMapper {

    public CreateProjectCommand toCommand(CreateProjectRequest request) {
        return new CreateProjectCommand(
                request.code(),
                request.name(),
                request.startAt()
        );
    }

    public AssignProjectMemberCommand toCommand(Long projectId, AssignProjectMemberRequest request) {
        return new AssignProjectMemberCommand(
                projectId,
                request.userId(),
                request.roleName()
        );
    }

    public ProjectResponse toResponse(Project project) {
        return new ProjectResponse(
                project.id(),
                project.code(),
                project.name(),
                project.status(),
                project.startAt()
        );
    }

    public ProjectSummaryResponse toResponse(ProjectSummary summary) {
        return new ProjectSummaryResponse(
                summary.projectId(),
                summary.code(),
                summary.name(),
                summary.status(),
                summary.startAt(),
                summary.memberCount()
        );
    }
}
