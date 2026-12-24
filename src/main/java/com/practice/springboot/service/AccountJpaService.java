package com.practice.springboot.service;

/*
    날짜: 2026-12-22 화요일
    주제: JPA Service 및 계좌 등록

    [개념]
    - DTO와 Entity 간 데이터 변환
    - existsById(): 기본키 존재 여부 확인
    - save(): Entity 저장

    [주의사항]
    - 비즈니스 로직은 Service에서 처리한다.
    - 중복 계좌번호를 검증한다.
 */

import com.practice.springboot.dto.AccountDTO;
import com.practice.springboot.entity.AccountEntity;
import com.practice.springboot.repository.AccountJpaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;

// Service 객체를 Spring Bean으로 등록
@Service
public class AccountJpaService {

    // 데이터베이스 접근을 위한 Repository 선언
    private final AccountJpaRepository repository;

    // 생성자 주입을 통해 Repository 객체 연결
    public AccountJpaService(AccountJpaRepository repository){
        this.repository = repository;
    }

    // CREATE: 계좌 등록
    public AccountDTO registerAccount(AccountDTO dto) {

        // 중복 계좌번호 확인
        if (repository.existsById(dto.getAccountNumber())) {
            throw new IllegalArgumentException("이미 등록된 계좌번호입니다.");
        }

        // DTO를 Entity로 변환
        AccountEntity entity = new AccountEntity(
                dto.getAccountNumber(),
                dto.getBalance(),
                dto.getAccountType()
        );

        // 데이터베이스에 저장
        AccountEntity saved = repository.save(entity);

        // 저장된 Entity를 DTO로 변환하여 반환
        return new AccountDTO(
                saved.getAccountNumber(),
                saved.getBalance(),
                saved.getAccountType()
        );
    }

    // READ: 계좌 조회
    public AccountDTO getAccount(int accountNumber){

        // 기본키로 계좌 조회 및 미존재 시 예외 발생
        AccountEntity entity = repository.findById(accountNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException("존재하지 않는 계좌입니다."));

        // 조회된 Entity를 DTO로 변환하여 반환
        return new AccountDTO(
                entity.getAccountNumber(),
                entity.getBalance(),
                entity.getAccountType()
        );
    }

    // UPDATE: 계좌 수정
    public AccountDTO updateAccount(int accountNumber, AccountDTO dto){

        // 수정할 계좌의 존재 여부 확인
        if (!repository.existsById(accountNumber)){
            throw new IllegalArgumentException("존재하지 않는 계좌입니다.");
        }

        // 기존 기본키를 유지하고 수정할 Entity 생성
        AccountEntity entity = new AccountEntity(
                accountNumber,
                dto.getBalance(),
                dto.getAccountType()
        );

        // 변경된 데이터 저장
        AccountEntity saved = repository.save(entity);

        // 수전된 Entity를 DTO로 변환하여 반환
        return new AccountDTO(
                saved.getAccountNumber(),
                saved.getBalance(),
                saved.getAccountType()
        );
    }

    // DELETE: 계좌 삭제
    public void deleteAccount(int accountNumber){

        // 삭제할 계좌의 존재 여부 확인
        if (!repository.existsById(accountNumber)){
            throw new IllegalArgumentException("존재하지 않는 계좌입니다.");
        }

        // 기본키를 기준으로 데이터 삭제
        repository.deleteById(accountNumber);
    }

    // READ: 전체 계좌 조회
    public List<AccountDTO> getAllAccounts(){

        List<AccountEntity> entities = repository.findAll();

        List<AccountDTO> accounts = new ArrayList<>();

        for (AccountEntity entity : entities){
            accounts.add(new AccountDTO(
                    entity.getAccountNumber(),
                    entity.getBalance(),
                    entity.getAccountType()
            ));
        }

        return accounts;
    }

    // 계좌 유형별 조회
    public List<AccountDTO> getAccountsByType(String accountType){

        List<AccountEntity> entities =
                repository.findByAccountType(accountType);

        List<AccountDTO> accounts = new ArrayList<>();

        for (AccountEntity entity : entities){
            accounts.add(new AccountDTO(
                    entity.getAccountNumber(),
                    entity.getBalance(),
                    entity.getAccountType()
            ));
        }

        return accounts;
    }

    // 최소 잔액을 기준으로 계좌 조회
    public List<AccountDTO> getAccountsByBalance(int balance){

        List<AccountEntity> entities =
                repository.findByBalanceGreaterThanEqual(balance);

        List<AccountDTO> accounts = new ArrayList<>();

        for (AccountEntity entity : entities){
            accounts.add(new AccountDTO(
                    entity.getAccountNumber(),
                    entity.getBalance(),
                    entity.getAccountType()
            ));
        }

        return accounts;
    }

    // 잔액 기준 내림차순 조회
    public List<AccountDTO> getAccountOrderByBalance(){

        List<AccountEntity> entities =
                repository.findAllByOrderByBalanceDesc();

        List<AccountDTO> accounts = new ArrayList<>();

        for (AccountEntity entity : entities){
            accounts.add(new AccountDTO(
                    entity.getAccountNumber(),
                    entity.getBalance(),
                    entity.getAccountType()
            ));

        }

        return accounts;
    }

    // 전체 계좌 페이징 조회
    public Page<AccountDTO> getAccountsByPage(int page, int size){

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("accountNumber").ascending()
        );

        Page<AccountEntity> entities = repository.findAll(pageable);

        return entities.map(entity -> new AccountDTO(
                entity.getAccountNumber(),
                entity.getBalance(),
                entity.getAccountType()
        ));
    }

    // 계좌 입금
    @Transactional
    public AccountDTO deposit(int accountNumber, int amount){

        AccountEntity entity = repository.findById(accountNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException("존재하지 않는 계좌입니다."));

        entity.deposit(amount);

        return new AccountDTO(
                entity.getAccountNumber(),
                entity.getBalance(),
                entity.getAccountType()
        );
    }

    // 계좌 출금
    @Transactional
    public AccountDTO withdraw(int accountNumber, int amount) {

        AccountEntity entity = repository.findById(accountNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException("존재하지 않는 계좌입니다."));

        entity.withdraw(amount);

        return new AccountDTO(
                entity.getAccountNumber(),
                entity.getBalance(),
                entity.getAccountType()
        );
    }

    // 계좌 이체
    @Transactional
    public void transfer(int fromAccountNumber,
                         int toAccountNumber,
                         int amount){

        AccountEntity fromAccount = repository.findById(fromAccountNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException("출금 계좌가 존재하지 않습니다."));

        fromAccount.withdraw(amount);

        AccountEntity toAccount = repository.findById(toAccountNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException("입금 계좌가 존재하지 않습니다."));


        toAccount.deposit(amount);
    }

}
