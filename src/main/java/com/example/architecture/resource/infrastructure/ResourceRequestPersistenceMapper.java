package com.example.architecture.resource.infrastructure;

import com.example.architecture.resource.application.command.CreateResourceRequestCommand;
import com.example.architecture.resource.domain.ResourceRequest;
import com.example.architecture.resource.domain.ResourceRequestStatus;
import org.springframework.stereotype.Component;

@Component
public class ResourceRequestPersistenceMapper {

    public ResourceRequestJpaEntity toNewEntity(CreateResourceRequestCommand command) {
        return new ResourceRequestJpaEntity(
                null,
                command.projectId(),
                command.requesterId(),
                command.resourceType(),
                command.quantity(),
                command.neededAt(),
                ResourceRequestStatus.REQUESTED
        );
    }

    public ResourceRequestJpaEntity toApprovedEntity(ResourceRequest resourceRequest) {
        return new ResourceRequestJpaEntity(
                resourceRequest.id(),
                resourceRequest.projectId(),
                resourceRequest.requesterId(),
                resourceRequest.resourceType(),
                resourceRequest.quantity(),
                resourceRequest.neededAt(),
                ResourceRequestStatus.APPROVED
        );
    }

    public ResourceRequest toDomain(ResourceRequestJpaEntity entity) {
        return new ResourceRequest(
                entity.getId(),
                entity.getProjectId(),
                entity.getRequesterId(),
                entity.getResourceType(),
                entity.getQuantity(),
                entity.getNeededAt(),
                entity.getStatus()
        );
    }
}
