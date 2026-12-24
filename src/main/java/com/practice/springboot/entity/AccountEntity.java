package com.practice.springboot.entity;

/*
    날짜: 2026-12-22 화요일
    주제: JPA Entity 및 테이블 매핑

    [개념]
    - @Entity: JPA에서 관리하는 객체
    - @Table: 매핑할 DB 테이블 지정
    - @Id: 기본키(PK) 지정
    - @Column: DB 컬럼 설정

    [주의사항]
    - Entity에는 기본 생성자가 필요하다.
    - 기본키는 반드시 지정해야 한다.
 */

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// JPA가 관리하는 Entity 객체로 지정
@Entity
// 데이터베이스의 accounts 테이블과 매핑
@Table(name = "accounts")
public class AccountEntity {

    // 기본키(PK) 지정
    @Id
    private int accountNumber;

    // 잔액 컬럼 생성 및 NULL 허용 금지
    @Column(nullable = false)
    private int balance;

    // 계좌 유형 컬럼 생성 및 NULL 허용 금지
    @Column(nullable = false)
    private String accountType;

    // JPA가 객체를 생성할 때 사용하는 기본 생성자
    protected AccountEntity() {

    }

    // 전달받은 데이터로 Entity 객체 생성
    public AccountEntity(int accountNumber, int balance, String accountType) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountType = accountType;
    }

    // 계좌번호 반환
    public int getAccountNumber() {
        return accountNumber;
    }

    // 잔액 반환
    public int getBalance() {
        return balance;
    }

    // 계좌 유형 반환
    public String getAccountType() {
        return accountType;
    }

    // 계좌 잔액 증가
    public void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("입금액은 0보다 커야 합니다.");
        }

        this.balance += amount;
    }

    // 계좌 잔액 차감
    public void withdraw(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("출금액은 0보다 커야 합니다.");
        }

        if (amount > this.balance) {
            throw new IllegalArgumentException("잔액이 부족합니다.");
        }
        this.balance -= amount;
    }
}