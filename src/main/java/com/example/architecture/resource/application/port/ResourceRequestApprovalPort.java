package com.example.architecture.resource.application.port;

import com.example.architecture.resource.domain.ResourceRequest;

public interface ResourceRequestApprovalPort {

    ResourceRequest approve(Long resourceRequestId);
}
