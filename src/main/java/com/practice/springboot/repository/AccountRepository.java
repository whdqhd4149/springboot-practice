package com.practice.springboot.repository;

/*
    날짜: 2026-12-18 금요일
    주제: Repository 계층 및 메모리 데이터 저장

    [개념]
    - Repository: 데이터 저장 및 조회를 담당하는 계층
    - @Repository: Repository 클래스를 Spring Bean으로 등록
    - HashMap: Key와 Value를 활용한 데이터 저장

    [주의사항]
    - 비즈니스 로직은 Service에서 처리한다.
    - 메모리에 저장된 데이터는 서버 종료 시 사라진다.
 */

import com.practice.springboot.dto.AccountDTO;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class AccountRepository {

    // Key: 계좌번호, Value: 계좌 객체
    private final Map<Integer, AccountDTO> accounts = new HashMap<>();

    // 계좌 저장
    public AccountDTO save(AccountDTO account){
        accounts.put(account.getAccountNumber(), account);
        return account;
    }

    // 계좌 조회
    public AccountDTO findByAccountNumber(int accountNumber){
        return accounts.get(accountNumber);
    }

    // 계좌 존재 여부 확인
    public boolean existsByAccountNumber(int accountNumber){
        return accounts.containsKey(accountNumber);
    }

    // 계좌 데이터 삭제
    public void deleteByAccountNumber(int accountNumber){
        accounts.remove(accountNumber);
    }
}