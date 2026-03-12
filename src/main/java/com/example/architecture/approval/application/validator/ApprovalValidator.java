package com.example.architecture.approval.application.validator;

import com.example.architecture.approval.application.command.ApproveResourceRequestCommand;
import com.example.architecture.approval.infrastructure.ApprovalJpaRepository;
import com.example.architecture.common.exception.BusinessException;
import com.example.architecture.common.exception.ErrorCode;
import com.example.architecture.user.application.port.UserReader;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ApprovalValidator {

    private final ApprovalJpaRepository approvalJpaRepository;
    private final UserReader userReader;

    public void validate(ApproveResourceRequestCommand command) {
        userReader.read(command.approverId());
        if (approvalJpaRepository.existsByResourceRequestId(command.resourceRequestId())) {
            throw new BusinessException(ErrorCode.APPROVAL_ALREADY_PROCESSED);
        }
    }
}
