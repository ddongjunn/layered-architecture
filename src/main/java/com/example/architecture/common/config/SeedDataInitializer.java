package com.example.architecture.common.config;

import com.example.architecture.user.domain.UserRole;
import com.example.architecture.user.infrastructure.UserJpaEntity;
import com.example.architecture.user.infrastructure.UserJpaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SeedDataInitializer {

    @Bean
    public CommandLineRunner seedData(UserJpaRepository userJpaRepository) {
        return args -> {
            if (userJpaRepository.count() == 0) {
                userJpaRepository.save(new UserJpaEntity("E1001", "Kim Min", UserRole.MANAGER, true));
                userJpaRepository.save(new UserJpaEntity("E1002", "Lee Jin", UserRole.EMPLOYEE, true));
            }
        };
    }
}
