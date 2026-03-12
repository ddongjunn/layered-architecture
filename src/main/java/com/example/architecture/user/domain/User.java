package com.example.architecture.user.domain;

public record User(
        Long id,
        String employeeNumber,
        String name,
        UserRole role,
        boolean active
) {
}
