package com.example.architecture.project.infrastructure;

import com.example.architecture.project.application.command.CreateProjectCommand;
import com.example.architecture.project.application.query.ProjectSummary;
import com.example.architecture.project.domain.Project;
import com.example.architecture.project.domain.ProjectStatus;
import org.springframework.stereotype.Component;

@Component
public class ProjectPersistenceMapper {

    public ProjectJpaEntity toEntity(CreateProjectCommand command) {
        return new ProjectJpaEntity(
                command.code(),
                command.name(),
                ProjectStatus.DRAFT,
                command.startAt()
        );
    }

    public Project toDomain(ProjectJpaEntity entity) {
        return new Project(
                entity.getId(),
                entity.getCode(),
                entity.getName(),
                entity.getStatus(),
                entity.getStartAt()
        );
    }

    public ProjectSummary toSummary(Project project, int memberCount) {
        return new ProjectSummary(
                project.id(),
                project.code(),
                project.name(),
                project.status(),
                project.startAt(),
                memberCount
        );
    }
}
