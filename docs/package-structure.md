# 패키지 구조

## 최상위 규칙
기술 레이어 이름만으로 최상위를 나누지 않는다.
최상위는 기능 기준으로 나눈다.

```text
com.example.architecture
├── common
├── user
├── project
├── resource
├── approval
└── integration
```

## 기능 내부 규칙
각 기능은 아래 네 계층을 기본으로 둔다.

```text
feature
├── presentation
├── application
├── domain
└── infrastructure
```

## application 세부 패키지
필요한 경우에만 아래처럼 나눈다.

```text
application
├── command
├── query
├── validator
├── mapper
├── port
└── facade
```

설명:
- `command`: 상태를 변경하는 서비스와 커맨드 모델
- `query`: 조회 서비스와 조회 모델
- `validator`: 비즈니스 검증
- `mapper`: application 내부 변환
- `port`: 다른 기능과 연결할 때 노출하는 좁은 계약
- `facade`: 여러 기능을 묶는 유스케이스

추가 규칙:
- HTTP request/response 변환은 가능하면 `presentation/mapper` 에 둔다.
- entity <-> domain 변환은 가능하면 `infrastructure` 에 둔다.
- 작은 기능에서는 mapper 를 하나만 두거나 생략할 수 있다.

## 이 저장소에서의 사용 예
- `project` 는 생성, 배정, 요약 조회가 있으므로 `command`, `query`, `validator`, `mapper`, `port` 를 둔다.
- `approval` 는 교차 기능 오케스트레이션이 있으므로 `facade` 를 둔다.
- `user` 는 단순 조회 예시만 필요하므로 `application/port` 만 둔다.

실무형 기준:
- `application` 에서 단순 JPA repository 를 직접 사용하는 것은 허용한다.
- 대신 외부 시스템과 캐시처럼 경계가 중요한 곳은 `port` 로 감싼다.

## 피해야 할 구조
- `controller`, `service`, `repository` 만 최상위에 두는 구조
- 작은 기능인데도 패키지를 억지로 많이 만드는 구조
- presentation 에서 여러 서비스를 직접 조합하는 구조
