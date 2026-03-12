package com.example.architecture.resource.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ResourceRequestJpaRepository extends JpaRepository<ResourceRequestJpaEntity, Long> {
}
