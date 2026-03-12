package com.example.architecture.approval.application.command;

public record ApproveResourceRequestCommand(
        Long resourceRequestId,
        Long approverId
) {
}
