package com.example.architecture.project.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectAssignmentJpaRepository extends JpaRepository<ProjectAssignmentJpaEntity, Long> {

    boolean existsByProjectIdAndUserId(Long projectId, Long userId);

    int countByProjectId(Long projectId);
}
