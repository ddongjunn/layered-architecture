package com.example.architecture.project.presentation.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import java.time.Instant;

public record CreateProjectRequest(
        @NotBlank(message = "프로젝트 코드는 필수입니다.")
        String code,
        @NotBlank(message = "프로젝트 이름은 필수입니다.")
        String name,
        @FutureOrPresent(message = "시작일은 오늘 이후여야 합니다.")
        Instant startAt
) {
}
