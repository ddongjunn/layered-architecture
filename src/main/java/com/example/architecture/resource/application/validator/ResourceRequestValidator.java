package com.example.architecture.resource.application.validator;

import com.example.architecture.common.exception.ValidationException;
import com.example.architecture.project.application.port.ProjectReader;
import com.example.architecture.user.application.port.UserReader;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ResourceRequestValidator {

    private final ProjectReader projectReader;
    private final UserReader userReader;

    public void validateCreate(Long projectId, Long requesterId, int quantity) {
        List<String> details = new ArrayList<>();

        projectReader.read(projectId);
        userReader.read(requesterId);

        if (quantity <= 0) {
            details.add("수량은 1 이상이어야 합니다.");
        }

        if (!details.isEmpty()) {
            throw new ValidationException(details);
        }
    }
}
