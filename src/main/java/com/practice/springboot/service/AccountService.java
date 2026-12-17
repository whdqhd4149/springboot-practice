package com.practice.springboot.service;

/*
    날짜: 2026-12-16 수요일
    주제: Service 계층 및 의존성 주입

    [개념]
    - @Service: Service 계층의 클래스를 Spring Bean으로 등록
    - Bean: Spring이 생성하고 관리하는 객체
    - IoC: 제어의 역전
    - DI: 의존성 주입

    [주의사항]
    - Service는 비즈니스 로직을 담당한다.
    - Controller는 HTTP 요청과 응답을 담당한다.
    - Service에서 HTTP 응답을 직접 처리하지 않는다.
 */

import org.springframework.stereotype.Service;
import com.practice.springboot.dto.AccountDTO;

@Service
public class AccountService {

    // 계좌 조회
    public String getAccount(int accountNumber) {
        return "계좌번호: " + accountNumber;
    }

    // 입금 금액 검증 및 요청 처리
    public String deposit(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("입금액은 0보다 커야 합니다.");
        }

        return amount + "원 입금 요청 성공";
    }

    // 계좌 등록 및 유효성 검사
    public AccountDTO registerAccount(AccountDTO account) {

        // 계좌번호 유효성 검사
        if (account.getAccountNumber() <= 0) {
            throw new IllegalArgumentException("잘못된 계좌번호입니다.");
        }

        // 잔애 유효성 검사
        if (account.getBalance() < 0) {
            throw new IllegalArgumentException("잔액은 음수일 수 없습니다.");
        }

        // 검증이 완료된 계좌 객체 변황
        return account;
    }
}