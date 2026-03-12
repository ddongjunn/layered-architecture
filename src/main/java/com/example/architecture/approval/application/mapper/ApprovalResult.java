package com.example.architecture.approval.application.mapper;

public record ApprovalResult(
        Long resourceRequestId,
        Long projectId,
        String status
) {
}
