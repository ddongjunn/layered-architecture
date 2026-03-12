package com.example.architecture.approval.infrastructure;

import com.example.architecture.approval.domain.ApprovalDecision;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "approvals")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ApprovalJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long resourceRequestId;

    private Long approverId;

    @Enumerated(EnumType.STRING)
    private ApprovalDecision decision;

    private Instant approvedAt;

    public ApprovalJpaEntity(Long resourceRequestId, Long approverId, ApprovalDecision decision, Instant approvedAt) {
        this.resourceRequestId = resourceRequestId;
        this.approverId = approverId;
        this.decision = decision;
        this.approvedAt = approvedAt;
    }
}
