package com.example.architecture.integration.infrastructure;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(ExternalSyncProperties.class)
public class IntegrationConfig {
}
