package com.example.architecture.project.application.query;

import com.example.architecture.common.exception.BusinessException;
import com.example.architecture.common.exception.ErrorCode;
import com.example.architecture.project.application.port.ProjectReader;
import com.example.architecture.project.application.port.ProjectSummaryCachePort;
import com.example.architecture.project.domain.Project;
import com.example.architecture.project.infrastructure.ProjectAssignmentJpaRepository;
import com.example.architecture.project.infrastructure.ProjectJpaEntity;
import com.example.architecture.project.infrastructure.ProjectJpaRepository;
import com.example.architecture.project.infrastructure.ProjectPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProjectQueryService implements ProjectReader {

    private final ProjectJpaRepository projectJpaRepository;
    private final ProjectAssignmentJpaRepository projectAssignmentJpaRepository;
    private final ProjectSummaryCachePort projectSummaryCachePort;
    private final ProjectPersistenceMapper projectPersistenceMapper;

    @Override
    @Transactional(readOnly = true)
    public Project read(Long projectId) {
        return getProject(projectId);
    }

    @Transactional(readOnly = true)
    public ProjectSummary getSummary(Long projectId) {
        ProjectSummary cached = projectSummaryCachePort.get(projectId);
        if (cached != null) {
            return cached;
        }

        Project project = getProject(projectId);
        ProjectSummary summary = buildSummary(project);
        projectSummaryCachePort.put(summary);

        return summary;
    }

    public void refreshSummary(Long projectId) {
        Project project = getProject(projectId);
        ProjectSummary summary = buildSummary(project);

        projectSummaryCachePort.put(summary);
    }

    private ProjectSummary buildSummary(Project project) {
        int memberCount = projectAssignmentJpaRepository.countByProjectId(project.id());
        return projectPersistenceMapper.toSummary(project, memberCount);
    }

    private Project getProject(Long projectId) {
        ProjectJpaEntity projectEntity = projectJpaRepository.findById(projectId)
                .orElseThrow(() -> new BusinessException(ErrorCode.PROJECT_NOT_FOUND));
        return projectPersistenceMapper.toDomain(projectEntity);
    }
}
