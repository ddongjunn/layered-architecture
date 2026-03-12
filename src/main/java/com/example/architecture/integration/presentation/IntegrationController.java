package com.example.architecture.integration.presentation;

import com.example.architecture.common.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/integration")
public class IntegrationController {

    @GetMapping("/info")
    public ApiResponse<String> info() {
        return ApiResponse.success("외부 연동은 infrastructure 어댑터에서 처리합니다.");
    }
}
