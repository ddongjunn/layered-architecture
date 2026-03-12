package com.example.architecture.common.response;

import java.time.Instant;
import java.util.List;

public record ErrorResponse(
        String code,
        String message,
        List<String> details,
        String path,
        Instant timestamp
) {
}
