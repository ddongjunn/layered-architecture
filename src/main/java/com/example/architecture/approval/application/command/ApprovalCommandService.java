package com.example.architecture.approval.application.command;

import com.example.architecture.approval.domain.Approval;
import com.example.architecture.approval.infrastructure.ApprovalJpaEntity;
import com.example.architecture.approval.infrastructure.ApprovalJpaRepository;
import com.example.architecture.approval.infrastructure.ApprovalPersistenceMapper;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ApprovalCommandService {

    private final ApprovalJpaRepository approvalJpaRepository;
    private final ApprovalPersistenceMapper approvalPersistenceMapper;

    @Transactional
    public Approval create(Long resourceRequestId, Long approverId) {
        ApprovalJpaEntity approvalEntity = approvalPersistenceMapper.toEntity(
                resourceRequestId,
                approverId,
                Instant.now()
        );
        ApprovalJpaEntity savedEntity = approvalJpaRepository.save(approvalEntity);

        return approvalPersistenceMapper.toDomain(savedEntity);
    }
}
