package com.example.architecture.common.exception;

import lombok.Getter;

import java.util.List;

@Getter
public class ValidationException extends BusinessException {

    private final List<String> details;

    public ValidationException(List<String> details) {
        super(ErrorCode.INVALID_REQUEST);
        this.details = details;
    }

}
