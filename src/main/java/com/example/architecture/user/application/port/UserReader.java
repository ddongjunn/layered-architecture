package com.example.architecture.user.application.port;

import com.example.architecture.user.domain.User;

public interface UserReader {

    User read(Long userId);
}
