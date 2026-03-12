package com.example.architecture.resource.application.port;

import com.example.architecture.resource.domain.ResourceRequest;

public interface ResourceRequestReader {

    ResourceRequest read(Long resourceRequestId);
}
