package com.example.architecture.project.application.validator;

import com.example.architecture.common.exception.BusinessException;
import com.example.architecture.common.exception.ErrorCode;
import com.example.architecture.project.application.port.ProjectReader;
import com.example.architecture.project.infrastructure.ProjectAssignmentJpaRepository;
import com.example.architecture.user.application.port.UserReader;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProjectValidator {

    private final ProjectReader projectReader;
    private final UserReader userReader;
    private final ProjectAssignmentJpaRepository projectAssignmentJpaRepository;

    public void validateAssignable(Long projectId, Long userId) {
        projectReader.read(projectId);
        userReader.read(userId);
        if (projectAssignmentJpaRepository.existsByProjectIdAndUserId(projectId, userId)) {
            throw new BusinessException(ErrorCode.PROJECT_MEMBER_ALREADY_EXISTS);
        }
    }
}
