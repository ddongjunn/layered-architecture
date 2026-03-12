package com.example.architecture.approval.presentation.mapper;

import com.example.architecture.approval.application.command.ApproveResourceRequestCommand;
import com.example.architecture.approval.application.mapper.ApprovalResult;
import com.example.architecture.approval.presentation.request.ApproveResourceRequest;
import com.example.architecture.approval.presentation.response.ApprovalResponse;
import org.springframework.stereotype.Component;

@Component
public class ApprovalPresentationMapper {

    public ApproveResourceRequestCommand toCommand(ApproveResourceRequest request) {
        return new ApproveResourceRequestCommand(
                request.resourceRequestId(),
                request.approverId()
        );
    }

    public ApprovalResponse toResponse(ApprovalResult result) {
        return new ApprovalResponse(
                result.resourceRequestId(),
                result.projectId(),
                result.status()
        );
    }
}
