# 외부 연동

## 원칙
외부 시스템 호출은 `integration.infrastructure` 에 둔다.
application 계층은 외부 라이브러리나 HTTP 세부 구현을 직접 알지 않는다.

## 이 저장소의 예시
- `ExternalSyncPort`: application 이 의존하는 계약
- `ExternalSyncClient`: infrastructure 구현
- `ApprovalFacade`: 외부 동기화를 호출하는 유스케이스

## 흐름

```text
ApprovalFacade
 -> ExternalSyncPort
 -> ExternalSyncClient
 -> 외부 시스템
```

## 왜 이렇게 두는가
- 외부 API 변경이 application 로 퍼지는 것을 줄일 수 있다.
- 재시도, 로깅, 예외 변환 위치가 분명해진다.
- 테스트에서 facade 를 더 쉽게 검증할 수 있다.

## skeleton 단계에서의 의도
실제 HTTP 호출 구현을 모두 넣으려는 것이 아니다.
“외부 연동은 어디에 둬야 하는가”를 보여주는 최소 예시만 유지한다.
