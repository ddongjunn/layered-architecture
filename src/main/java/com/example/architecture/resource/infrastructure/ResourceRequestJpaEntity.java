package com.example.architecture.resource.infrastructure;

import com.example.architecture.resource.domain.ResourceRequestStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "resource_requests")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ResourceRequestJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long projectId;

    private Long requesterId;

    private String resourceType;

    private int quantity;

    private Instant neededAt;

    @Enumerated(EnumType.STRING)
    private ResourceRequestStatus status;

    public ResourceRequestJpaEntity(
            Long id,
            Long projectId,
            Long requesterId,
            String resourceType,
            int quantity,
            Instant neededAt,
            ResourceRequestStatus status
    ) {
        this.id = id;
        this.projectId = projectId;
        this.requesterId = requesterId;
        this.resourceType = resourceType;
        this.quantity = quantity;
        this.neededAt = neededAt;
        this.status = status;
    }

    public void approve() {
        this.status = ResourceRequestStatus.APPROVED;
    }
}
