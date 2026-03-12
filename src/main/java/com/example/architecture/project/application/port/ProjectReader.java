package com.example.architecture.project.application.port;

import com.example.architecture.project.domain.Project;

public interface ProjectReader {

    Project read(Long projectId);
}
