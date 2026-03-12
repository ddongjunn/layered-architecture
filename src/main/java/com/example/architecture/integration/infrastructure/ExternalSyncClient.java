package com.example.architecture.integration.infrastructure;

import com.example.architecture.common.exception.ExternalApiException;
import com.example.architecture.integration.application.port.ExternalSyncPort;
import com.example.architecture.integration.domain.ExternalSyncResult;
import com.example.architecture.resource.domain.ResourceRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class ExternalSyncClient implements ExternalSyncPort {

    private final ExternalSyncProperties properties;

    @Override
    public ExternalSyncResult syncApprovedRequest(ResourceRequest resourceRequest) {
        try {
            log.info(
                    "external sync request. baseUrl={}, requestId={}",
                    properties.baseUrl(),
                    resourceRequest.id()
            );
            return new ExternalSyncResult("sync-" + resourceRequest.id());
        } catch (Exception exception) {
            throw new ExternalApiException(exception);
        }
    }
}
