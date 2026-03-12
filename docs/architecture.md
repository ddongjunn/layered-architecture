# 아키텍처

## 목표
이 프로젝트는 팀 표준 구조를 설명하기 위한 Spring Boot 스켈레톤이다.
실서비스 구현보다 구조를 이해하기 쉽게 보여주는 데 초점을 둔다.

## 기본 방향
- 모놀리식 구조를 유지한다.
- 기능 기준으로 패키지를 나눈다.
- 계층 책임을 명확하게 유지한다.
- 복잡한 추상화보다 읽기 쉬운 흐름을 우선한다.
- 엄격한 계층 순도보다 실무에서 유지하기 쉬운 구조를 우선한다.

## 최상위 기능
- `common`: 공통 설정, 예외 처리, 응답 형식, 로깅, 모니터링
- `user`: 다른 기능에서 참조하는 사용자 조회 예시
- `project`: 프로젝트 생성, 멤버 배정, 요약 조회
- `resource`: 리소스 요청 생성과 상태 변경
- `approval`: 승인 유스케이스와 교차 기능 오케스트레이션
- `integration`: 외부 시스템 연동 위치

## 실무형 의존 기준

```text
presentation -> application -> domain
presentation -> application -> other feature port
infrastructure -> application port
infrastructure -> domain
```

위 방향은 기본 원칙이다.
하지만 이 저장소는 strict layered architecture 를 강제하지 않는다.

실무 기준:
- application 이 단순 persistence 를 위해 Spring Data JPA repository 를 직접 사용할 수 있다.
- application 이 persistence mapper 를 직접 사용할 수 있다.
- 대신 외부 연동, 캐시, 타 feature 연결은 port 로 분리한다.
- controller 는 여전히 얇게 유지한다.

즉, 이 저장소는 느슨하지만 통제된 layered architecture 를 기준으로 한다.

## facade 를 쓰는 경우
승인은 한 기능 안에서 끝나지 않는다.
리소스 요청 승인, 승인 이력 저장, 외부 동기화, 캐시 갱신이 같이 움직이므로 `approval.application.facade` 에 모아 둔다.

## 일부러 하지 않은 것
- 기능마다 모든 추상화를 만들지 않았다.
- 모든 개념에 인터페이스를 붙이지 않았다.
- 완전한 운영 기능처럼 많은 예제 클래스를 두지 않았다.
- 단순 DB 저장까지 모두 port 와 adapter 로 감싸지 않았다.
