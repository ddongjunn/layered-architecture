package com.example.architecture.approval.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ApprovalJpaRepository extends JpaRepository<ApprovalJpaEntity, Long> {

    boolean existsByResourceRequestId(Long resourceRequestId);
}
