package com.example.architecture.user.infrastructure;

import com.example.architecture.common.exception.BusinessException;
import com.example.architecture.common.exception.ErrorCode;
import com.example.architecture.user.application.port.UserReader;
import com.example.architecture.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserReaderAdapter implements UserReader {

    private final UserJpaRepository userJpaRepository;

    @Override
    public User read(Long userId) {
        return userJpaRepository.findById(userId)
                .map(entity -> new User(
                        entity.getId(),
                        entity.getEmployeeNumber(),
                        entity.getName(),
                        entity.getRole(),
                        entity.isActive()
                ))
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
    }
}
