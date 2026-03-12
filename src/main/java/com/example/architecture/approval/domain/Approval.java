package com.example.architecture.approval.domain;

import java.time.Instant;

public record Approval(
        Long resourceRequestId,
        Long approverId,
        ApprovalDecision decision,
        Instant approvedAt
) {
}
