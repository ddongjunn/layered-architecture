package com.example.architecture.approval.infrastructure;

import com.example.architecture.approval.domain.Approval;
import com.example.architecture.approval.domain.ApprovalDecision;
import java.time.Instant;
import org.springframework.stereotype.Component;

@Component
public class ApprovalPersistenceMapper {

    public ApprovalJpaEntity toEntity(Long resourceRequestId, Long approverId, Instant approvedAt) {
        return new ApprovalJpaEntity(
                resourceRequestId,
                approverId,
                ApprovalDecision.APPROVED,
                approvedAt
        );
    }

    public Approval toDomain(ApprovalJpaEntity entity) {
        return new Approval(
                entity.getResourceRequestId(),
                entity.getApproverId(),
                entity.getDecision(),
                entity.getApprovedAt()
        );
    }
}
