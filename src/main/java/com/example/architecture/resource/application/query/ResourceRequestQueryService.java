package com.example.architecture.resource.application.query;

import com.example.architecture.common.exception.BusinessException;
import com.example.architecture.common.exception.ErrorCode;
import com.example.architecture.resource.application.port.ResourceRequestReader;
import com.example.architecture.resource.domain.ResourceRequest;
import com.example.architecture.resource.infrastructure.ResourceRequestJpaEntity;
import com.example.architecture.resource.infrastructure.ResourceRequestJpaRepository;
import com.example.architecture.resource.infrastructure.ResourceRequestPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ResourceRequestQueryService implements ResourceRequestReader {

    private final ResourceRequestPersistenceMapper resourceRequestPersistenceMapper;
    private final ResourceRequestJpaRepository resourceRequestJpaRepository;

    @Override
    @Transactional(readOnly = true)
    public ResourceRequest read(Long resourceRequestId) {
        return getResourceRequest(resourceRequestId);
    }

    private ResourceRequest getResourceRequest(Long resourceRequestId) {
        ResourceRequestJpaEntity requestEntity = resourceRequestJpaRepository.findById(resourceRequestId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_REQUEST_NOT_FOUND));

        return resourceRequestPersistenceMapper.toDomain(requestEntity);
    }
}
