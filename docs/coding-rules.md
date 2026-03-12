# 코딩 규칙

## 기본 원칙
- 구조 설명에 도움이 되는 코드만 남긴다.
- 작고 명확한 이름을 쓴다.
- 읽기 쉬운 흐름을 우선한다.

## controller
- HTTP 요청과 응답만 다룬다.
- 하나의 application service 또는 facade 로 위임한다.
- 비즈니스 로직을 넣지 않는다.

## application
- 유스케이스 실행 위치다.
- transaction boundary 를 둔다.
- command 와 query 는 필요할 때만 분리한다.
- 다른 기능과 연결할 때는 `port` 를 우선한다.
- 단순 persistence 는 직접 JPA repository 를 사용해도 된다.
- 대신 외부 연동, 캐시, 타 기능 연결은 경계를 명확히 둔다.

## domain
- 상태와 핵심 모델을 둔다.
- HTTP, JPA 세부사항을 직접 알지 않게 한다.

## infrastructure
- JPA entity
- Spring Data repository
- Redis adapter
- external client
- persistence mapper

## 하지 말 것
- 의미 없는 interface / implementation 쌍 만들기
- entity 를 응답 DTO 로 그대로 쓰기
- 외부 API 호출을 application service 안에 넣기
- 작은 기능인데 패키지를 과하게 세분화하기
- 단순 CRUD 인데도 과도하게 port 와 adapter 를 늘리기
