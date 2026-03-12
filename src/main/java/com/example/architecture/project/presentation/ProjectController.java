package com.example.architecture.project.presentation;

import com.example.architecture.common.response.ApiResponse;
import com.example.architecture.project.application.command.CreateProjectCommand;
import com.example.architecture.project.application.command.ProjectCommandService;
import com.example.architecture.project.application.query.ProjectQueryService;
import com.example.architecture.project.domain.Project;
import com.example.architecture.project.presentation.mapper.ProjectPresentationMapper;
import com.example.architecture.project.presentation.request.AssignProjectMemberRequest;
import com.example.architecture.project.presentation.request.CreateProjectRequest;
import com.example.architecture.project.presentation.response.ProjectResponse;
import com.example.architecture.project.presentation.response.ProjectSummaryResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectCommandService projectCommandService;
    private final ProjectQueryService projectQueryService;
    private final ProjectPresentationMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ProjectResponse> create(@Valid @RequestBody CreateProjectRequest request) {
        CreateProjectCommand command = mapper.toCommand(request);
        Project project = projectCommandService.create(command);
        return ApiResponse.success(mapper.toResponse(project));
    }

    @PostMapping("/{projectId}/members")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ApiResponse<Void> assignMember(
            @PathVariable Long projectId,
            @Valid @RequestBody AssignProjectMemberRequest request
    ) {
        projectCommandService.assignMember(mapper.toCommand(projectId, request));
        return ApiResponse.success(null);
    }

    @GetMapping("/{projectId}/summary")
    public ApiResponse<ProjectSummaryResponse> getSummary(@PathVariable Long projectId) {
        return ApiResponse.success(mapper.toResponse(projectQueryService.getSummary(projectId)));
    }
}
