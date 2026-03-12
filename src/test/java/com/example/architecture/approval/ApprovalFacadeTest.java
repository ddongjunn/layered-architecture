package com.example.architecture.approval;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.architecture.approval.application.command.ApprovalCommandService;
import com.example.architecture.approval.application.command.ApproveResourceRequestCommand;
import com.example.architecture.approval.application.facade.ApprovalFacade;
import com.example.architecture.approval.application.mapper.ApprovalResult;
import com.example.architecture.approval.application.mapper.ApprovalResultMapper;
import com.example.architecture.approval.application.validator.ApprovalValidator;
import com.example.architecture.integration.application.port.ExternalSyncPort;
import com.example.architecture.integration.domain.ExternalSyncResult;
import com.example.architecture.project.application.command.ProjectCommandService;
import com.example.architecture.project.application.query.ProjectQueryService;
import com.example.architecture.resource.application.port.ResourceRequestApprovalPort;
import com.example.architecture.resource.domain.ResourceRequest;
import com.example.architecture.resource.domain.ResourceRequestStatus;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class ApprovalFacadeTest {

    @Test
    void approveCoordinatesOnlyNecessaryCollaborators() {
        ApprovalValidator approvalValidator = Mockito.mock(ApprovalValidator.class);
        ApprovalCommandService approvalCommandService = Mockito.mock(ApprovalCommandService.class);
        ApprovalResultMapper approvalResultMapper = new ApprovalResultMapper();
        ResourceRequestApprovalPort resourceRequestApprovalPort = Mockito.mock(ResourceRequestApprovalPort.class);
        ExternalSyncPort externalSyncPort = Mockito.mock(ExternalSyncPort.class);
        ProjectCommandService projectCommandService = Mockito.mock(ProjectCommandService.class);

        ApprovalFacade facade = new ApprovalFacade(
                approvalValidator,
                approvalCommandService,
                approvalResultMapper,
                resourceRequestApprovalPort,
                externalSyncPort,
                projectCommandService
        );

        ResourceRequest approved = new ResourceRequest(
                1L, 10L, 2L, "GPU", 2, Instant.parse("2026-03-15T00:00:00Z"), ResourceRequestStatus.APPROVED
        );
        ApproveResourceRequestCommand command = new ApproveResourceRequestCommand(1L, 100L);

        when(resourceRequestApprovalPort.approve(1L)).thenReturn(approved);
        when(externalSyncPort.syncApprovedRequest(approved)).thenReturn(new ExternalSyncResult("sync-1"));

        ApprovalResult result = facade.approve(command);

        assertThat(result.projectId()).isEqualTo(10L);
        assertThat(result.status()).isEqualTo("APPROVED");
        verify(approvalValidator).validate(command);
        verify(approvalCommandService).create(1L, 100L);
        verify(projectCommandService).refreshSummaryCache(10L);
    }
}
