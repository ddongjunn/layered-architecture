package com.example.architecture.common.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    INVALID_REQUEST(HttpStatus.BAD_REQUEST, "COMMON-400", "잘못된 요청입니다."),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "USER-404", "사용자를 찾을 수 없습니다."),
    PROJECT_NOT_FOUND(HttpStatus.NOT_FOUND, "PROJECT-404", "프로젝트를 찾을 수 없습니다."),
    PROJECT_MEMBER_ALREADY_EXISTS(HttpStatus.CONFLICT, "PROJECT-409", "이미 프로젝트에 배정된 사용자입니다."),
    RESOURCE_REQUEST_NOT_FOUND(HttpStatus.NOT_FOUND, "RESOURCE-404", "리소스 요청을 찾을 수 없습니다."),
    RESOURCE_REQUEST_INVALID_STATE(HttpStatus.CONFLICT, "RESOURCE-409", "리소스 요청 상태가 올바르지 않습니다."),
    APPROVAL_ALREADY_PROCESSED(HttpStatus.CONFLICT, "APPROVAL-409", "이미 처리된 승인입니다."),
    EXTERNAL_SYNC_FAILED(HttpStatus.BAD_GATEWAY, "INTEGRATION-502", "외부 동기화에 실패했습니다."),
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "COMMON-500", "서버 내부 오류가 발생했습니다.");

    private final HttpStatus status;
    private final String code;
    private final String message;
}
