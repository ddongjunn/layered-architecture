package com.example.architecture.approval.application.facade;

import com.example.architecture.approval.application.command.ApprovalCommandService;
import com.example.architecture.approval.application.command.ApproveResourceRequestCommand;
import com.example.architecture.approval.application.mapper.ApprovalResultMapper;
import com.example.architecture.approval.application.mapper.ApprovalResult;
import com.example.architecture.approval.application.validator.ApprovalValidator;
import com.example.architecture.integration.application.port.ExternalSyncPort;
import com.example.architecture.project.application.command.ProjectCommandService;
import com.example.architecture.project.application.query.ProjectQueryService;
import com.example.architecture.resource.application.port.ResourceRequestApprovalPort;
import com.example.architecture.resource.domain.ResourceRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ApprovalFacade {

    private final ApprovalValidator approvalValidator;
    private final ApprovalCommandService approvalCommandService;
    private final ApprovalResultMapper approvalResultMapper;
    private final ResourceRequestApprovalPort resourceRequestApprovalPort;
    private final ExternalSyncPort externalSyncPort;
    private final ProjectCommandService projectCommandService;

    @Transactional
    public ApprovalResult approve(ApproveResourceRequestCommand command) {
        approvalValidator.validate(command);

        ResourceRequest approvedRequest = resourceRequestApprovalPort.approve(command.resourceRequestId());
        approvalCommandService.create(command.resourceRequestId(), command.approverId());
        externalSyncPort.syncApprovedRequest(approvedRequest);
        projectCommandService.refreshSummaryCache(approvedRequest.projectId());
        return approvalResultMapper.toResult(approvedRequest);
    }
}
