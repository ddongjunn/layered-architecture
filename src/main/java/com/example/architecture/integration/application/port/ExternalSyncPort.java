package com.example.architecture.integration.application.port;

import com.example.architecture.integration.domain.ExternalSyncResult;
import com.example.architecture.resource.domain.ResourceRequest;

public interface ExternalSyncPort {

    ExternalSyncResult syncApprovedRequest(ResourceRequest resourceRequest);
}
