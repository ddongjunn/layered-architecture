package com.example.architecture.resource.presentation.mapper;

import com.example.architecture.resource.application.command.CreateResourceRequestCommand;
import com.example.architecture.resource.domain.ResourceRequest;
import com.example.architecture.resource.presentation.request.CreateResourceRequest;
import com.example.architecture.resource.presentation.response.ResourceRequestResponse;
import org.springframework.stereotype.Component;

@Component
public class ResourceRequestPresentationMapper {

    public CreateResourceRequestCommand toCommand(CreateResourceRequest request) {
        return new CreateResourceRequestCommand(
                request.projectId(),
                request.requesterId(),
                request.resourceType(),
                request.quantity(),
                request.neededAt()
        );
    }

    public ResourceRequestResponse toResponse(ResourceRequest resourceRequest) {
        return new ResourceRequestResponse(
                resourceRequest.id(),
                resourceRequest.projectId(),
                resourceRequest.requesterId(),
                resourceRequest.resourceType(),
                resourceRequest.quantity(),
                resourceRequest.neededAt(),
                resourceRequest.status()
        );
    }
}
