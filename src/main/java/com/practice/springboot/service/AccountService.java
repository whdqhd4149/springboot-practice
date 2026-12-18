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

import com.practice.springboot.repository.AccountRepository;
import org.springframework.stereotype.Service;
import com.practice.springboot.dto.AccountDTO;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    // 계좌 조회
    public AccountDTO getAccount(int accountNumber) {

        // Repository에서 계좌 조회
        AccountDTO account = accountRepository.findByAccountNumber(accountNumber);

        // 계좌 존재 여부 검사
        if (account == null){
            throw new IllegalArgumentException("존재하지 않는 계좌입니다.");
        }

        // 조회된 계좌 객체 반환
        return account;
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

        // 잔액 유효성 검사
        if (account.getBalance() < 0) {
            throw new IllegalArgumentException("잔액은 음수일 수 없습니다.");
        }

        // 중복 계좌번호 검사
        if (accountRepository.existsByAccountNumber(account.getAccountNumber())){
            throw new IllegalArgumentException("이미 등록된 계좌번호입니다.");
        }

        // 검증 완료 후 Repository에 저장
        return accountRepository.save(account);
    }

    public AccountDTO updateAccount(int accountNumber, AccountDTO account){

        // 수정 대상 계좌 존재 여부 확인
        if(!accountRepository.existsByAccountNumber(accountNumber)){
            throw new IllegalArgumentException("존재하지 않는 계좌입니다.");
        }

        // URL과 요청 본문의 계좌번호 일치 여부 확인
        if (accountNumber != account.getAccountNumber()){
            throw new IllegalArgumentException("계좌번호가 일치하지 않습니다.");
        }

        // 기존 계좌 정보 덮어쓰기
        return accountRepository.save(account);
    }

    // 계좌 삭제
    public void deleteAccount(int accountNumber){

        // 계좌 존재 여부 확인
        if (!accountRepository.existsByAccountNumber(accountNumber)){
            throw new IllegalArgumentException("존재하지 않는 계좌입니다.");
        }

        // Repository에 삭제 요청
        accountRepository.deleteByAccountNumber(accountNumber);
    }
}