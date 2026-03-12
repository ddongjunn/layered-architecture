package com.example.architecture.resource.presentation;

import com.example.architecture.common.response.ApiResponse;
import com.example.architecture.resource.application.command.CreateResourceRequestCommand;
import com.example.architecture.resource.application.command.ResourceRequestCommandService;
import com.example.architecture.resource.domain.ResourceRequest;
import com.example.architecture.resource.presentation.mapper.ResourceRequestPresentationMapper;
import com.example.architecture.resource.presentation.request.CreateResourceRequest;
import com.example.architecture.resource.presentation.response.ResourceRequestResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/resource-requests")
@RequiredArgsConstructor
public class ResourceRequestController {

    private final ResourceRequestCommandService resourceRequestCommandService;
    private final ResourceRequestPresentationMapper resourceRequestPresentationMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ResourceRequestResponse> create(@Valid @RequestBody CreateResourceRequest request) {
        CreateResourceRequestCommand command = resourceRequestPresentationMapper.toCommand(request);
        ResourceRequest resourceRequest = resourceRequestCommandService.create(command);
        ResourceRequestResponse response = resourceRequestPresentationMapper.toResponse(resourceRequest);
        return ApiResponse.success(response);
    }
}
