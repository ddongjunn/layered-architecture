# 요청 흐름

## 기본 흐름

```text
HTTP 요청
 -> Controller
 -> Request DTO 검증
 -> Presentation Mapper
 -> Application Service 또는 Facade
 -> Business Validator
 -> JPA / Redis / External Client
 -> Response DTO
 -> ApiResponse
```

## 프로젝트 생성

```text
POST /api/v1/projects
 -> ProjectController
 -> ProjectPresentationMapper
 -> ProjectCommandService
 -> ProjectPersistenceMapper
 -> ProjectJpaRepository
 -> ProjectResponse
```

## 리소스 요청 생성

```text
POST /api/v1/resource-requests
 -> ResourceRequestController
 -> ResourceRequestPresentationMapper
 -> ResourceRequestCommandService
 -> ResourceRequestValidator
 -> ProjectReader / UserReader
 -> ResourceRequestPersistenceMapper
 -> ResourceRequestJpaRepository
```

## 승인 처리

```text
POST /api/v1/approvals
 -> ApprovalController
 -> ApprovalPresentationMapper
 -> ApprovalFacade
 -> ApprovalValidator
 -> ResourceRequestApprovalPort
 -> ApprovalCommandService
 -> ApprovalResultMapper
 -> ExternalSyncPort
 -> ProjectQueryService.refreshSummary()
```

## 중요한 규칙
- controller 는 흐름을 조합하지 않는다.
- 여러 기능이 엮이면 facade 에 모은다.
- 다른 기능을 호출할 때는 가능한 한 좁은 port 로 연결한다.
- 단순 persistence 는 application 에서 직접 repository 를 써도 된다.
