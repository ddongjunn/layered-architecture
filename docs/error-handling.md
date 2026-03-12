# 예외 처리

## 공통 구성
- `ErrorCode`
- `BusinessException`
- `ValidationException`
- `ExternalApiException`
- `GlobalExceptionHandler`
- `ErrorResponse`

## 목적
- 어떤 API 에서 오류가 나도 응답 형식을 같게 유지한다.
- 비즈니스 오류와 시스템 오류를 구분한다.
- 외부 연동 오류도 내부 형식으로 변환한다.

## 응답 예시

```json
{
  "success": false,
  "data": null,
  "error": {
    "code": "PROJECT-404",
    "message": "프로젝트를 찾을 수 없습니다.",
    "details": [],
    "path": "/api/v1/projects/1/summary",
    "timestamp": "2026-03-11T10:15:30+09:00"
  }
}
```

## 규칙
- 요청 형식 오류는 Bean Validation 과 `GlobalExceptionHandler` 로 처리한다.
- 비즈니스 규칙 오류는 `BusinessException` 계열로 던진다.
- 외부 시스템 호출 실패는 `ExternalApiException` 으로 감싼다.
- controller 에서 직접 오류 응답 객체를 만들지 않는다.
