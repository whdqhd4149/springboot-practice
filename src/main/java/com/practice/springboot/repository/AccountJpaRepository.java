package com.practice.springboot.repository;

/*
    날짜: 2026-12-22 화요일
    주제: JpaRepository를 활용한 데이터 관리

    [개념]
    - JpaRepository: 기본 CRUD 기능을 제공하는 인터페이스
    - Entity: 관리할 데이터 객체
    - ID: Entity의 기본키 자료형

    [주의사항]
    - JpaRepository의 제네릭에는 Entity와 기본키 자료형을 지정한다.
 */

import com.practice.springboot.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// JpaRepository를 상속받아 데이터베이스 CRUD 기능 사용
public interface AccountJpaRepository
        extends JpaRepository <AccountEntity, Integer> {

    List<AccountEntity> findByAccountType(String accountType);

    // 특정 금액 이상의 잔액을 가진 계좌 조회
    List<AccountEntity> findByBalanceGreaterThanEqual(int balance);

    // 잔액이 높은 순서대로 전체 계좌 조회
    List<AccountEntity> findAllByOrderByBalanceDesc();

    // AccountEntity: 관리할 Entity
    // Integer: Entity의 기본키(PK) 자료형

    // save(): 데이터 등록 및 수정
    // findById(): 기본키로 데이터 조회
    // findAll(): 전체 데이터 조회
    // existsById(): 데이터 존재 여부 확인
    // deleteById(): 기본키로 데이터 삭제
}
