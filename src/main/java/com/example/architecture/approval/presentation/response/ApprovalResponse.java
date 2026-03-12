package com.example.architecture.approval.presentation.response;

public record ApprovalResponse(
        Long resourceRequestId,
        Long projectId,
        String status
) {
}
