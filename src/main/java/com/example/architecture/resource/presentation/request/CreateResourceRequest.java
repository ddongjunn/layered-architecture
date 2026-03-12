package com.example.architecture.resource.presentation.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;

public record CreateResourceRequest(
        @NotNull(message = "프로젝트 ID는 필수입니다.")
        Long projectId,
        @NotNull(message = "요청자 ID는 필수입니다.")
        Long requesterId,
        @NotBlank(message = "리소스 유형은 필수입니다.")
        String resourceType,
        @Min(value = 1, message = "수량은 1 이상이어야 합니다.")
        int quantity,
        @FutureOrPresent(message = "필요일은 오늘 이후여야 합니다.")
        Instant neededAt
) {
}
