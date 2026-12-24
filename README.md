# Spring Boot Practice

Spring Boot 및 REST API 기초 학습을 위한 실습 저장소

## 개발 환경
- Java 17
- Spring Boot 4.2.0
- Gradle
- IntelliJ IDEA
- Git / GitHub

## 학습 목표
- Spring Boot 핵심 개념 이해
- REST API 설계 및 구현
- 계층형 아키텍처 이해
- 실무형 백엔드 개발 역량 향상

---

## Day 01 - Spring Boot 기초 및 REST API

### 핵심 개념
- Spring과 Spring Boot의 차이
- 프로젝트 구조 및 의존성
- 내장 Tomcat 서버
- HTTP 요청과 응답
- @SpringBootApplication
- @RestController
- @GetMapping
- DTO, JSON, Jackson

### 기본 실습
- Spring Boot 프로젝트 생성
- 내장 서버 실행 및 브라우저 접속
- Controller 생성
- 문자열 및 정수 반환

### 추가 실습
- AccountDTO 클래스 구현
- Java 객체의 JSON 변환
- List<AccountDTO>를 활용한 계좌 목록 반환

### 구현 API
| Method | URL | 기능 |
|---|---|---|
| GET | /hello | 문자열 반환 |
| GET | /stock | 종목명 조회 |
| GET | /balance | 계좌 잔액 조회 |
| GET | /account | 계좌 상세 조회 |
| GET | /accounts | 계좌 목록 조회 |

---

## Day 02 - HTTP 요청 및 응답 처리

### 핵심 개념
- HTTP Method 및 CRUD
- @RequestMapping
- @RequestParam
- @PathVariable
- required 및 defaultValue
- @PostMapping
- @RequestBody
- ResponseEntity
- 직렬화(Serialization) 및 역직렬화(Deserialization)
- HTTP 상태 코드

### 기본 실습
- AccountController 생성
- 공통 요청 경로 설정
- 단일 및 다중 쿼리 파라미터 전달
- 필수 파라미터 및 기본값 설정
- URL 경로 변수 전달

### 추가 실습
- PathVariable과 RequestParam 동시 사용
- POST 요청을 통한 JSON 데이터 전달
- IntelliJ HTTP Client 활용
- 계좌 등록 요청 데이터 유효성 검사
- ResponseEntity를 활용한 상태 코드 및 응답 데이터 제어

### 오류 해결
- 400 Bad Request
- 404 Not Found
- 405 Method Not Allowed

### 구현 API

| Method | URL | 기능 |
|---|---|---|
| GET | /api/accounts/balance | 잔액 조회 |
| GET | /api/accounts/number | 계좌번호 조회 |
| GET | /api/accounts/search | 계좌 검색 조건 전달 |
| GET | /api/accounts/order | 주문 정보 전달 |
| GET | /api/accounts/filter | 선택 파라미터 처리 |
| GET | /api/accounts/history | 페이징 조건 전달 |
| GET | /api/accounts/{accountNumber} | 특정 계좌번호 조회 |
| GET | /api/accounts/{accountNumber}/transactions | 거래 내역 조회 조건 전달 |
| POST | /api/accounts/register | 계좌 등록 요청 및 유효성 검사 |

## Day 03 - 계층형 아키텍처 및 의존성 주입

### 핵심 개념
- Layered Architecture
- Spring Container
- Bean
- IoC(Inversion of Control)
- DI(Dependency Injection)
- Constructor Injection

### 기본 실습
- Controller와 Service 계층 분리
- @Service를 활용한 Bean 등록
- 생성자 주입을 통한 객체 연결
- Service 메서드를 활용한 계좌 조회

### 추가 실습
- 입금 금액 유효성 검증
- IllegalArgumentException 및 try-catch 활용
- ResponseEntity를 활용한 HTTP 응답 처리
- curl을 활용한 GET 외 POST 요청 테스트
- 정상 입금 요청 및 음수·0원 입금 요청 검증

## Day 4 - 전역 예외 처리 및 오류 응답 DTO

### 핵심 개념
- @RestControllerAdvice
- @ExceptionHandler
- 전역 예외 처리
- 오류 응답 DTO
- 계층별 역할 분리

### 기본 실습
- GlobalExceptionHandler 구현
- Controller 내부 try-catch 제거
- Service 계층에서 유효성 검사 및 예외 발생
- ErrorResponseDTO를 활용한 JSON 오류 응답 반환

### 추가 실습
- Postman을 활용한 REST API 테스트
- 정상 요청 및 잘못된 요청의 HTTP 상태 코드 확인
- @RequestParam과 @RequestBody의 데이터 전달 방식 복습

## Day 5 - Validation(유효성 검증)

### 핵심 개념
- Bean Validation
- @Valid
- @Positive
- @PositiveOrZero
- @NotBlank
- MethodArgumentNotValidException

### 기본 실습
- Validation 의존성 추가
- DTO 필드별 유효성 검증 조건 설정
- Controller 요청 데이터 검증
- 정상 및 유효성 검증 실패 테스트

### 추가 실습
- GlobalExceptionHandler를 활용한 검증 예외 처리
- ErrorResponseDTO를 활용한 오류 응답 형식 통일
- Postman을 활용한 REST API 테스트
- DTO 유효성 검증과 Service 비즈니스 로직 검증의 차이 학습

## Day 6 - Repository 및 REST API CRUD

### 핵심 개념
- Repository
- 3계층 아키텍처
- CRUD
- @PutMapping
- @DeleteMapping
- HTTP 204 No Content

### 기본 실습
- Repository 계층 생성
- HashMap 기반 데이터 저장
- Service와 Repository 의존성 주입
- 계좌 등록, 조회, 수정, 삭제 기능 구현

### 추가 실습
- 중복 계좌번호 검증
- 수정 대상 및 삭제 대상 존재 여부 검증
- 전역 예외 처리 연동
- Postman을 활용한 CRUD 테스트

## Day 7 - JPA 및 데이터베이스 기반 CRUD

### 핵심 개념
- ORM, JPA, Hibernate
- H2 Database
- @Entity, @Table, @Id, @Column
- JpaRepository
- DTO와 Entity의 차이
- Optional 및 orElseThrow()

### 기본 실습
- JPA 및 H2 의존성 추가
- 데이터베이스 연결 설정
- Entity 클래스 생성 및 테이블 자동 생성
- JpaRepository 인터페이스 구현
- Controller, Service, Repository 계층 연결
- DTO와 Entity 간 데이터 변환

### 추가 실습
- 데이터베이스 기반 계좌 CRUD 구현
- 중복 계좌번호 및 데이터 존재 여부 검증
- 서버 재시작 후 데이터 유지 확인
- Postman을 활용한 REST API 테스트
- 클래스별 핵심 주석 및 데이터 처리 흐름 정리

### 구현 API

| Method | URL | 기능 |
|---|---|---|
| POST | /api/jpa/accounts | 계좌 등록 |
| GET | /api/jpa/accounts/{accountNumber} | 계좌 조회 |
| PUT | /api/jpa/accounts/{accountNumber} | 계좌 수정 |
| DELETE | /api/jpa/accounts/{accountNumber} | 계좌 삭제 |

## Day 8 - JPA 검색, 정렬 및 페이징

### 핵심 개념
- Query Method
- 조건 검색 및 데이터 정렬
- Pageable, PageRequest, Page
- Pagination
- Lambda Expression
- Page.map()

### 기본 실습
- JpaRepository를 활용한 전체 계좌 조회
- 계좌 유형별 조건 검색 구현
- 최소 잔액 기준 계좌 조회 구현
- 잔액 기준 내림차순 정렬 구현

### 추가 실습
- PageRequest를 활용한 페이징 조건 설정
- Page 객체를 활용한 페이징 응답 반환
- map()과 람다식을 활용한 Entity-DTO 변환
- Postman 및 curl을 활용한 REST API 테스트
- 전체 데이터 수 및 페이지 정보 확인

### 구현 API

| Method | URL | 기능 |
|---|---|---|
| GET | /api/jpa/accounts | 전체 계좌 조회 |
| GET | /api/jpa/accounts/type | 계좌 유형별 검색 |
| GET | /api/jpa/accounts/balance | 최소 잔액 기준 검색 |
| GET | /api/jpa/accounts/sort | 잔액 기준 내림차순 정렬 |
| GET | /api/jpa/accounts/page | 계좌 페이징 조회 |

## Day 09 - JPA 트랜잭션 및 변경 감지

### 핵심 개념
- 트랜잭션(Transaction)
- @Transactional
- 영속성 컨텍스트(Persistence Context)
- 변경 감지(Dirty Checking)
- Commit / Rollback

### 기본 실습
- Entity 입금 및 출금 메서드 구현
- 입출금 금액 및 잔액 유효성 검증
- Service 계층 트랜잭션 적용
- 변경 감지를 활용한 데이터 수정

### 추가 실습
- 계좌 간 이체 기능 구현
- 예외 발생 시 트랜잭션 롤백 확인
- Postman을 활용한 정상 및 예외 요청 테스트

### 구현 API
| Method | URL | 기능 |
|---|---|---|
| POST | /api/jpa/accounts/{accountNumber}/deposit | 계좌 입금 |
| POST | /api/jpa/accounts/{accountNumber}/withdraw | 계좌 출금 |
| POST | /api/jpa/accounts/transfer | 계좌 이체 |
