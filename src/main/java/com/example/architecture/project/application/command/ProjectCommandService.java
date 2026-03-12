package com.example.architecture.project.application.command;
import com.example.architecture.common.exception.BusinessException;
import com.example.architecture.common.exception.ErrorCode;
import com.example.architecture.project.application.port.ProjectSummaryCachePort;
import com.example.architecture.project.application.query.ProjectSummary;
import com.example.architecture.project.application.validator.ProjectValidator;
import com.example.architecture.project.domain.Project;
import com.example.architecture.project.infrastructure.ProjectAssignmentJpaEntity;
import com.example.architecture.project.infrastructure.ProjectAssignmentJpaRepository;
import com.example.architecture.project.infrastructure.ProjectJpaEntity;
import com.example.architecture.project.infrastructure.ProjectJpaRepository;
import com.example.architecture.project.infrastructure.ProjectPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProjectCommandService {

    private final ProjectJpaRepository projectJpaRepository;
    private final ProjectAssignmentJpaRepository projectAssignmentJpaRepository;
    private final ProjectSummaryCachePort projectSummaryCachePort;
    private final ProjectValidator projectValidator;
    private final ProjectPersistenceMapper mapper;

    @Transactional
    public Project create(CreateProjectCommand command) {
        ProjectJpaEntity projectEntity = mapper.toEntity(command);
        ProjectJpaEntity savedEntity = projectJpaRepository.save(projectEntity);

        return mapper.toDomain(savedEntity);
    }

    @Transactional
    public void assignMember(AssignProjectMemberCommand command) {
        projectValidator.validateAssignable(command.projectId(), command.userId());

        ProjectAssignmentJpaEntity assignment = new ProjectAssignmentJpaEntity(
                command.projectId(),
                command.userId(),
                command.roleName()
        );
        projectAssignmentJpaRepository.save(assignment);
        refreshSummaryCache(command.projectId());
    }

    public void refreshSummaryCache(Long projectId) {
        ProjectJpaEntity entity = projectJpaRepository.findById(projectId)
                .orElseThrow(() -> new BusinessException(ErrorCode.PROJECT_NOT_FOUND));

        Project project = mapper.toDomain(entity);
        int memberCount = projectAssignmentJpaRepository.countByProjectId(projectId);
        ProjectSummary summary = mapper.toSummary(project, memberCount);

        projectSummaryCachePort.put(summary);
    }
}
