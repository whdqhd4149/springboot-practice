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
