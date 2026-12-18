package com.practice.springboot.dto;

/*
    날짜: 2026-12-15 화요일
    주제: DTO 및 JSON 데이터 반환

    [개념]
    - DTO: 데이터를 전달하기 위한 객체
    - JSON: 데이터를 주고받기 위한 형식
    - Getter: 객체의 필드값을 반환하는 메서드

    [주의사항]
    - DTO는 데이터 전달을 목적으로 사용한다.
    - 실제 입금, 출금 등의 비즈니스 로직은 별도로 관리한다.
 */

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class AccountDTO {

    @Positive(message = "계좌번호는 0보다 커야 합니다.")
    private int accountNumber;

    // 잔액은 0 이상이어야 한다
    @PositiveOrZero(message = "잔액은 0 이상이어야 합니다.")
    private int balance;

    // 계좌 유형은 비어 있으면 안 된다.
    @NotBlank(message = "계좌 유형을 입력해야 합니다.")
    private String accountType;

    public AccountDTO(int accountNumber, int balance, String accountType){
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountType = accountType;
    }

    public int getAccountNumber(){
        return accountNumber;
    }

    public int getBalance(){
        return balance;
    }

    public String getAccountType(){
        return accountType;
    }
}