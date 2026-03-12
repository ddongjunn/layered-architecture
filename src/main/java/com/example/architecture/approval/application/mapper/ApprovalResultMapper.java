package com.example.architecture.approval.application.mapper;

import com.example.architecture.resource.domain.ResourceRequest;
import org.springframework.stereotype.Component;

@Component
public class ApprovalResultMapper {

    public ApprovalResult toResult(ResourceRequest resourceRequest) {
        return new ApprovalResult(
                resourceRequest.id(),
                resourceRequest.projectId(),
                resourceRequest.status().name()
        );
    }
}
