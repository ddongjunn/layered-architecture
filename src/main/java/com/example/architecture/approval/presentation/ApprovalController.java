package com.example.architecture.approval.presentation;

import com.example.architecture.approval.application.command.ApproveResourceRequestCommand;
import com.example.architecture.approval.application.facade.ApprovalFacade;
import com.example.architecture.approval.application.mapper.ApprovalResult;
import com.example.architecture.approval.presentation.mapper.ApprovalPresentationMapper;
import com.example.architecture.approval.presentation.request.ApproveResourceRequest;
import com.example.architecture.approval.presentation.response.ApprovalResponse;
import com.example.architecture.common.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/approvals")
@RequiredArgsConstructor
public class ApprovalController {

    private final ApprovalFacade approvalFacade;
    private final ApprovalPresentationMapper mapper;

    @PostMapping
    public ApiResponse<ApprovalResponse> approve(@Valid @RequestBody ApproveResourceRequest request) {
        ApproveResourceRequestCommand command = mapper.toCommand(request);
        ApprovalResult result = approvalFacade.approve(command);
        ApprovalResponse response = mapper.toResponse(result);
        return ApiResponse.success(response);
    }
}
