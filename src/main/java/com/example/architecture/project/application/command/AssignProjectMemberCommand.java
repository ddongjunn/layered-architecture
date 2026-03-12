package com.example.architecture.project.application.command;

public record AssignProjectMemberCommand(
        Long projectId,
        Long userId,
        String roleName
) {
}
