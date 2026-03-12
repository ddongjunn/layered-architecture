package com.example.architecture.integration.infrastructure;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "external.resource-sync")
public record ExternalSyncProperties(
        String baseUrl
) {
}
