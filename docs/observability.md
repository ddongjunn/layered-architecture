# 관측성

## 포함한 항목
- Spring Boot Actuator
- Micrometer
- Prometheus endpoint
- 요청 추적용 `X-Request-Id`

## 왜 넣었는가
스켈레톤 단계에서도 “어디에 메트릭을 남기는가”와 “로그를 어떻게 연결하는가”는 기준이 필요하다.
복잡한 메트릭 helper 까지 넣지는 않고, actuator 와 prometheus 노출 위치만 유지한다.

## 로그 규칙
- 요청 헤더에 `X-Request-Id` 가 있으면 사용한다.
- 없으면 서버에서 생성한다.
- 응답 헤더에도 같은 값을 넣는다.

## 운영에서 보통 추가할 것
- HTTP 상태 코드 비율
- 외부 연동 실패율
- 주요 유스케이스 응답 시간
- JVM 메모리와 스레드 지표
