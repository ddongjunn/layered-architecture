package com.example.architecture.project.presentation.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AssignProjectMemberRequest(
        @NotNull(message = "사용자 ID는 필수입니다.")
        Long userId,
        @NotBlank(message = "역할명은 필수입니다.")
        String roleName
) {
}
