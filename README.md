# Spring Boot 아키텍처 스켈레톤

이 저장소는 완성형 서비스 구현이 목적이 아니라,
새 프로젝트를 시작할 때 공통 구조와 책임 분리를 빠르게 설명하기 위한 저장소입니다.

즉, 이 코드는 "바로 모든 기능을 운영할 수준"을 보여주기보다,
"어떤 패키지 구조와 계층 기준으로 시작할 것인가"를 설명하는 예제에 가깝습니다.

## 1. 이 저장소의 목적

이 저장소는 아래 내용을 팀 내에서 공유하기 위한 기준 예제입니다.

- 기능 기준 패키지 구조를 어떻게 나눌지
- layered architecture 를 코드로 어떻게 표현할지
- controller, application, domain, infrastructure 책임을 어디까지 나눌지
- 외부 연동, Redis, 예외 처리, API 응답 형식을 어디에 둘지
- 얇은 controller 와 명시적인 use case 흐름을 어떻게 유지할지

이 저장소에서 중요한 것은 기능 완성도보다 구조 설명력입니다.

## 1.1 이 프로젝트가 제공하는 기능 개요

이 스켈레톤은 아래 업무 흐름을 예제로 설명합니다.

- 시스템에 이미 등록된 사용자가 있다.
- 사용자가 프로젝트를 생성할 수 있다.
- 생성된 프로젝트에 멤버를 배정할 수 있다.
- 프로젝트 단위로 필요한 자원을 요청할 수 있다.
- 자원 요청 1건을 승인할 수 있다.
- 승인 시 외부 연동과 캐시 갱신이 함께 수행된다.

즉, 이 프로젝트는
"유저 -> 프로젝트 -> 프로젝트 멤버 -> 자원 요청 -> 승인"
으로 이어지는 업무 흐름을 설명하기 위한 구조 예제입니다.

## 1.2 도메인 개념 모델

현재 스켈레톤의 도메인 개념은 아래처럼 이해하면 됩니다.

```text
User
  - 시스템에 존재하는 사용자
  - 프로젝트에 멤버로 배정될 수 있음
  - 자원 요청의 요청자 또는 승인자가 될 수 있음

Project
  - 업무를 수행하는 단위 프로젝트
  - 여러 명의 멤버를 가질 수 있음
  - 여러 건의 자원 요청을 가질 수 있음

ProjectMember
  - Project 와 User 를 연결하는 개념
  - 특정 사용자가 어떤 프로젝트에 어떤 역할로 참여하는지 표현

ResourceRequest
  - 특정 프로젝트에 대해 필요한 자원을 요청하는 개념
  - 요청자(User), 대상 프로젝트(Project), 수량, 필요 시점 정보를 가짐
  - REQUESTED -> APPROVED 상태 흐름을 가짐

Approval
  - ResourceRequest 1건에 대한 승인 이력
  - 누가 승인했는지와 언제 승인했는지 기록
```

관계를 간단히 그리면 아래와 같습니다.

```text
User
 ├─< ProjectMember >─ Project
 └───────────────┐
                 └─< ResourceRequest >─ Project
                                  │
                                  └─ Approval
```

설명:
- 한 명의 `User` 는 여러 프로젝트에 멤버로 참여할 수 있다.
- 하나의 `Project` 는 여러 명의 멤버를 가질 수 있다.
- 하나의 `Project` 는 여러 건의 `ResourceRequest` 를 가질 수 있다.
- 하나의 `ResourceRequest` 는 한 번의 `Approval` 처리 흐름을 가진다.

## 2. 핵심 아키텍처 원칙
layered architecture 

- controller 는 얇게 유지한다.
- 유스케이스 흐름은 application service 또는 facade 에 둔다.
- 단순한 DB 저장/조회는 application 이 JPA repository 를 직접 사용할 수 있다.
- 대신 외부 연동, 캐시, 타 기능 연결처럼 경계가 중요한 부분은 port 로 분리한다.
- DTO, domain, entity 는 구분하되 모든 지점에 과한 추상화는 만들지 않는다.

### 2.1 기능 기준 패키지
최상위 패키지는 기술 레이어 이름이 아니라 기능 이름으로 나눕니다.

```text
com.example.architecture
├── common
├── user
├── project
├── resource
├── approval
└── integration
```

### 2.2 기능 내부는 레이어로 분리
각 기능 안에서는 아래 네 계층을 기본으로 유지합니다.

```text
feature
├── presentation
├── application
├── domain
└── infrastructure
```

### 2.3 application 은 필요할 때만 세분화
모든 기능에 억지로 많은 패키지를 만들지 않습니다.
필요한 경우에만 아래 패키지를 둡니다.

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
- `command`: 상태를 변경하는 use case
- `query`: 조회 use case
- `validator`: 비즈니스 검증
- `mapper`: application 내부 변환
- `port`: 다른 기능 또는 외부와 연결하는 좁은 계약
- `facade`: 여러 기능을 묶는 오케스트레이션

추가 기준:
- HTTP request/response 변환은 `presentation/mapper` 에 둔다.
- entity <-> domain 변환은 `infrastructure` 에 둔다.

|                 | 역할                           | 위치                  | 형태        |
|-----------------|------------------------------|---------------------|-----------|
| Reader          | 타 기능에서 이 도메인 데이터를 읽을 때 쓰는 계약 | application/port    | interface |
| Command Service | 도메인의 상태를 변경하는 유스케이스          | application/command | class     |
| Query Service   | 도메인의 데이터를 조회하는 유스케이스         | application/query   | class     |

### 2.4 controller 는 HTTP 만 담당
- request validation 진입점
- request -> command 변환 호출
- application service 또는 facade 호출
- response 반환

controller 에서 여러 기능을 직접 조합하지 않습니다.

### 2.5 facade 는 정말 필요할 때만 사용
이 저장소에서 facade 는 `approval` 에만 있습니다.
승인 처리 시 다음 작업이 같이 일어나기 때문입니다.

- 리소스 요청 상태 변경
- 승인 이력 저장
- 외부 동기화 호출
- 프로젝트 요약 캐시 갱신

이 흐름은 단일 서비스 하나보다 facade 로 표현하는 편이 더 읽기 쉽습니다.

## 3. 현재 예제 기능 설명

이 저장소는 아래 예제 시나리오를 중심으로 구성돼 있습니다.

### 3.1 프로젝트 생성
- 엔드포인트: `POST /api/v1/projects`
- 담당 계층:
  - `ProjectController`
  - `project.presentation.mapper.ProjectPresentationMapper`
  - `ProjectCommandService`
  - `project.infrastructure.ProjectPersistenceMapper`
  - `ProjectJpaRepository`

설명:
- 사용자가 프로젝트 생성 요청을 보냅니다.
- controller 는 request DTO 를 command 로 변환합니다.
- command service 는 유스케이스 흐름만 담당합니다.
- persistence mapper 가 저장용 entity 와 domain 변환을 담당합니다.

### 3.2 프로젝트 멤버 배정
- 엔드포인트: `POST /api/v1/projects/{projectId}/members`
- 담당 계층:
  - `ProjectController`
  - `ProjectCommandService`
  - `ProjectValidator`
  - `ProjectAssignmentJpaRepository`

설명:
- 프로젝트 존재 여부와 사용자 존재 여부를 확인합니다.
- 중복 배정인지 검증합니다.
- 배정 정보를 저장합니다.
- 저장 후 프로젝트 요약 캐시를 갱신합니다.

### 3.3 프로젝트 요약 조회
- 엔드포인트: `GET /api/v1/projects/{projectId}/summary`
- 담당 계층:
  - `ProjectController`
  - `ProjectQueryService`
  - `ProjectSummaryRedisAdapter`

설명:
- 조회 시 먼저 Redis 캐시를 확인합니다.
- 캐시가 없으면 DB 기준으로 요약 정보를 만듭니다.
- 요약 결과는 다시 Redis 에 저장합니다.

### 3.4 리소스 요청 생성
- 엔드포인트: `POST /api/v1/resource-requests`
- 담당 계층:
  - `ResourceRequestController`
  - `resource.presentation.mapper.ResourceRequestPresentationMapper`
  - `ResourceRequestCommandService`
  - `ResourceRequestValidator`
  - `resource.infrastructure.ResourceRequestPersistenceMapper`

설명:
- 요청 형식은 request DTO 에서 검증합니다.
- presentation mapper 가 request 를 command 로 변환합니다.
- 비즈니스 검증은 validator 에서 처리합니다.
- persistence mapper 가 entity 생성과 domain 변환을 담당합니다.

### 3.5 리소스 요청 승인
- 엔드포인트: `POST /api/v1/approvals`
- 담당 계층:
  - `ApprovalController`
  - `approval.presentation.mapper.ApprovalPresentationMapper`
  - `ApprovalFacade`
  - `ApprovalValidator`
  - `ApprovalCommandService`
  - `approval.application.mapper.ApprovalResultMapper`
  - `ExternalSyncPort`
  - `ProjectQueryService`

설명:
- 승인 가능 여부를 확인합니다.
- 리소스 요청 상태를 승인 상태로 변경합니다.
- 승인 이력을 저장합니다.
- 외부 시스템 동기화를 호출합니다.
- 프로젝트 요약 캐시를 갱신합니다.

이 흐름은 스켈레톤에서 facade 가 필요한 대표 예시입니다.

## 4. 공통 패키지 설명

### common.config
- OpenAPI
- Redis
- 샘플 초기 데이터

### common.exception
- `ErrorCode`
- `BusinessException`
- `ValidationException`
- `ExternalApiException`
- `GlobalExceptionHandler`

### common.response
- `ApiResponse`
- `ErrorResponse`

### common.logging
- `X-Request-Id` 기반 요청 추적

### common.monitoring
- Actuator 와 Prometheus 기반 관측성 설정 위치

## 5. 요청 흐름 예시

### 프로젝트 생성 흐름

```text
POST /api/v1/projects
 -> ProjectController
 -> project.presentation.mapper.ProjectPresentationMapper
 -> ProjectCommandService
 -> project.infrastructure.ProjectPersistenceMapper
 -> ProjectJpaRepository
 -> ProjectResponse
```

### 승인 흐름

```text
POST /api/v1/approvals
 -> ApprovalController
 -> approval.presentation.mapper.ApprovalPresentationMapper
 -> ApprovalFacade
 -> ApprovalValidator
 -> ResourceRequestApprovalPort
 -> ApprovalCommandService
 -> ExternalSyncPort
 -> ProjectQueryService.refreshSummary()
 -> ApprovalResponse
```

## 6. 이 저장소에서 일부러 단순화한 부분

이 저장소는 설명용 스켈레톤이므로 일부 구현을 단순화했습니다.

- 모든 기능에 완전한 domain repository abstraction 을 만들지 않았습니다.
- 단순 persistence 는 application 이 직접 Spring Data JPA repository 를 사용할 수 있게 두었습니다.
- 외부 연동은 실제 HTTP 클라이언트 완성본 대신 구조 예시만 남겼습니다.
- Redis 직렬화도 이해하기 쉬운 최소 예제로 유지했습니다.
- outbox, event, 분산락, 재시도 정책 등은 넣지 않았습니다.

실서비스로 확장할 때는 이 지점들을 요구사항에 맞게 보강하면 됩니다.

## 7. 실행 방법

```bash
./gradlew test
./gradlew bootRun
```

## 8. 주요 확인 엔드포인트

- `POST /api/v1/projects`
- `POST /api/v1/projects/{projectId}/members`
- `GET /api/v1/projects/{projectId}/summary`
- `POST /api/v1/resource-requests`
- `POST /api/v1/approvals`
- `GET /api/v1/integration/info`
- `GET /actuator/health`
- `GET /actuator/prometheus`
- `GET /swagger-ui.html`

## 9. 문서

- [docs/architecture.md](docs/architecture.md)
- [docs/package-structure.md](docs/package-structure.md)
- [docs/request-flow.md](docs/request-flow.md)
- [docs/error-handling.md](docs/error-handling.md)
- [docs/observability.md](docs/observability.md)
- [docs/coding-rules.md](docs/coding-rules.md)
- [docs/external-integration.md](docs/external-integration.md)

## 10. 이 저장소를 팀에서 보는 방법

이 저장소는 다음 질문에 답하기 위한 기준 예제입니다.

- 새 기능을 추가할 때 어느 패키지에 두어야 하는가?
- controller 와 service 의 책임 경계는 어디인가?
- 외부 연동은 어디서 처리해야 하는가?
- 여러 기능을 묶는 흐름은 어디에 두어야 하는가?
- Redis, 예외 처리, API 응답 형식은 어떻게 통일할 것인가?

따라서 이 저장소를 사용할 때는
"이 구조를 그대로 복사해야 하나?" 보다
"우리 팀이 구조와 책임을 어떻게 설명하고 합의할 것인가?"에 더 초점을 두는 것이 좋습니다.
