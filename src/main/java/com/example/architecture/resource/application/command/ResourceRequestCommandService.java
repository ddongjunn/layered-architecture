package com.example.architecture.resource.application.command;

import com.example.architecture.common.exception.BusinessException;
import com.example.architecture.common.exception.ErrorCode;
import com.example.architecture.resource.application.port.ResourceRequestApprovalPort;
import com.example.architecture.resource.application.port.ResourceRequestReader;
import com.example.architecture.resource.application.validator.ResourceRequestValidator;
import com.example.architecture.resource.domain.ResourceRequest;
import com.example.architecture.resource.domain.ResourceRequestStatus;
import com.example.architecture.resource.infrastructure.ResourceRequestJpaEntity;
import com.example.architecture.resource.infrastructure.ResourceRequestJpaRepository;
import com.example.architecture.resource.infrastructure.ResourceRequestPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ResourceRequestCommandService implements ResourceRequestApprovalPort {

    private final ResourceRequestJpaRepository resourceRequestJpaRepository;
    private final ResourceRequestValidator resourceRequestValidator;
    private final ResourceRequestPersistenceMapper resourceRequestPersistenceMapper;

    @Transactional
    public ResourceRequest create(CreateResourceRequestCommand command) {
        resourceRequestValidator.validateCreate(command.projectId(), command.requesterId(), command.quantity());

        ResourceRequestJpaEntity requestEntity = resourceRequestPersistenceMapper.toNewEntity(command);
        ResourceRequestJpaEntity savedEntity = resourceRequestJpaRepository.save(requestEntity);

        return resourceRequestPersistenceMapper.toDomain(savedEntity);
    }

    /**
     * QueryService는 조회 유스케이스(캐시, 집계, 외부 노출)를 위한 것이고, CommandService가 변경 작업 전에 현재 상태를 가져오는 것은 Command 자신의 책임입니다.
     * QueryService와 CommandService가 같은 repository를 각자 직접 사용하는 것은 중복이 아니라 목적이 다른 별도의 접근
     */
    @Override
    @Transactional
    public ResourceRequest approve(Long resourceRequestId) {
        ResourceRequestJpaEntity entity = resourceRequestJpaRepository.findById(resourceRequestId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_REQUEST_NOT_FOUND));

        if (entity.getStatus() != ResourceRequestStatus.REQUESTED) {
            throw new BusinessException(ErrorCode.RESOURCE_REQUEST_INVALID_STATE);
        }

        entity.approve();
        return resourceRequestPersistenceMapper.toDomain(entity);
    }
}
