package com.example.architecture.project.infrastructure;

import com.example.architecture.project.application.port.ProjectSummaryCachePort;
import com.example.architecture.project.application.query.ProjectSummary;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProjectSummaryRedisAdapter implements ProjectSummaryCachePort {

    private static final String KEY_PREFIX = "project:summary:";

    private final StringRedisTemplate stringRedisTemplate;

    @Override
    public ProjectSummary get(Long projectId) {
        String value = stringRedisTemplate.opsForValue().get(KEY_PREFIX + projectId);
        if (value == null) {
            return null;
        }

        String[] tokens = value.split("\\|");
        return new ProjectSummary(
                Long.valueOf(tokens[0]),
                tokens[1],
                tokens[2],
                com.example.architecture.project.domain.ProjectStatus.valueOf(tokens[3]),
                Instant.parse(tokens[4]),
                Integer.parseInt(tokens[5])
        );
    }

    @Override
    public void put(ProjectSummary summary) {
        String value = "%s|%s|%s|%s|%s|%s".formatted(
                summary.projectId(),
                summary.code(),
                summary.name(),
                summary.status(),
                summary.startAt(),
                summary.memberCount()
        );
        stringRedisTemplate.opsForValue().set(KEY_PREFIX + summary.projectId(), value);
    }
}
