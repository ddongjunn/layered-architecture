package com.example.architecture.project.application.port;

import com.example.architecture.project.application.query.ProjectSummary;

public interface ProjectSummaryCachePort {

    ProjectSummary get(Long projectId);

    void put(ProjectSummary summary);
}
