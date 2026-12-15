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

public class AccountDTO {

    private int accountNumber;
    private int balance;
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