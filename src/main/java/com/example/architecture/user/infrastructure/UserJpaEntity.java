package com.example.architecture.user.infrastructure;

import com.example.architecture.user.domain.UserRole;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeNumber;

    private String name;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    private boolean active;

    public UserJpaEntity(String employeeNumber, String name, UserRole role, boolean active) {
        this.employeeNumber = employeeNumber;
        this.name = name;
        this.role = role;
        this.active = active;
    }
}
