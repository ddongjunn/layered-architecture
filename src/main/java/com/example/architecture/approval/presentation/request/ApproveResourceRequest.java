package com.example.architecture.approval.presentation.request;

import jakarta.validation.constraints.NotNull;

public record ApproveResourceRequest(
        @NotNull(message = "리소스 요청 ID는 필수입니다.")
        Long resourceRequestId,
        @NotNull(message = "승인자 ID는 필수입니다.")
        Long approverId
) {
}
