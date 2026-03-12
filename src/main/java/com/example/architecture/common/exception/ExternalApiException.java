package com.example.architecture.common.exception;

public class ExternalApiException extends BusinessException {

    public ExternalApiException(Throwable cause) {
        super(ErrorCode.EXTERNAL_SYNC_FAILED);
        initCause(cause);
    }
}
