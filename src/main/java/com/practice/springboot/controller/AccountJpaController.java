package com.practice.springboot.controller;

/*
    날짜: 2026-12-22
    주제: JPA 기반 계좌 등록 API

    [개념]
    - Controller와 Service 연결
    - @RequestBody: JSON 요청 데이터 변환
    - @Valid: 요청 데이터 유효성 검증

    [주의사항]
    - 기존 Controller의 요청 경로와 중복되지 않아야 한다.
 */

import com.practice.springboot.dto.AccountDTO;
import com.practice.springboot.entity.AccountEntity;
import com.practice.springboot.service.AccountJpaService;
import com.practice.springboot.service.AccountService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
import org.springframework.data.domain.Page;

// REST API 요청 및 JSON 응답 처리
@RestController
// 공통 요청 경로 설정
@RequestMapping("/api/jpa/accounts")
public class AccountJpaController {

    // 비즈니스 로직 처리를 위한 Service 선언
    private final AccountJpaService service;

    // 생성자 주입을 통해 Service 객체 연결
    public AccountJpaController(AccountJpaService service){
        this.service = service;
    }

    // CREATE: POST 요청을 통한 계좌 등록
    @PostMapping
    public ResponseEntity<AccountDTO> registerAccount(
            @Valid @RequestBody AccountDTO dto) {

        // JSON 데이터를 검증하고 등록 성공 시 201 반환
        return ResponseEntity.status(201)
                .body(service.registerAccount(dto));
    }

    // READ: GET 요청을 통한 계좌 조회
    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountDTO> getAccount(
            @PathVariable int accountNumber){

        // URL에서 계좌번호를 받아 조회 후 200 반환
        return ResponseEntity.ok(service.getAccount(accountNumber));
    }

    // UPDATE: PUT 요청을 통한 계좌 수정
    @PutMapping("/{accountNumber}")
    public ResponseEntity<AccountDTO> updateAccount(
            @PathVariable int accountNumber,
            @Valid @RequestBody AccountDTO dto){

        // 계좌번호와 수정 데이터를 Service에 전달하고 200 반환
        return ResponseEntity.ok(
                service.updateAccount(accountNumber, dto)
        );
    }

    // DELETE: DELETE 요청을 통한 계좌 삭제
    @DeleteMapping("/{accountNumber}")
    public ResponseEntity<Void> deleteAccount(
            @PathVariable int accountNumber){

        // Service에 계좌 삭제 요청
        service.deleteAccount(accountNumber);

        // 삭제 성공 시 응답 본문 없이 204 반환
        return ResponseEntity.noContent().build();
    }

    // READ: 전체 계좌 조회
    @GetMapping
    public ResponseEntity<List<AccountDTO>> getAllAccounts(){

        return ResponseEntity.ok(service.getAllAccounts());
    }

    // 계좌 유형별 조회
    @GetMapping("/type")
    public ResponseEntity<List<AccountDTO>> getAccountsByType(
            @RequestParam String accountType){

        return ResponseEntity.ok(
                service.getAccountsByType(accountType)
        );
    }

    // 최소 잔액 기준 계좌 조회 API
    @GetMapping("/balance")
    public ResponseEntity<List<AccountDTO>> getAccountsByBalance(
            @RequestParam int balance){

        return ResponseEntity.ok(
                service.getAccountsByBalance(balance)
        );
    }

    // 잔액 기준 내림차순 조회 API
    @GetMapping("/sort")
    public ResponseEntity<List<AccountDTO>> getAccountsOrderByBalance(){

        return ResponseEntity.ok(
                service.getAccountOrderByBalance()
        );
    }

    //전체 계좌 페이징 조회 API
    @GetMapping("/page")
    public ResponseEntity<Page<AccountDTO>> getAccountsByPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size){

        return ResponseEntity.ok(
                service.getAccountsByPage(page, size)
        );
    }

    // 계좌 입금 API
    @PostMapping("/{accountNumber}/deposit")
    public ResponseEntity<AccountDTO> deposit(
            @PathVariable int accountNumber,
            @RequestParam int amount) {

        return ResponseEntity.ok(
                service.deposit(accountNumber, amount)
        );
    }

    // 계좌 출금 API
    @PostMapping("/{accountNumber}/withdraw")
    public ResponseEntity<AccountDTO> withdraw(
            @PathVariable int accountNumber,
            @RequestParam int amount) {

        return ResponseEntity.ok(
                service.withdraw(accountNumber, amount)
        );
    }

    // 계좌 이체 API
    @PostMapping("/transfer")
    public ResponseEntity<Void> transfer(
            @RequestParam int fromAccountNumber,
            @RequestParam int toAccountNumber,
            @RequestParam int amount) {
        service.transfer(fromAccountNumber, toAccountNumber, amount);

        return ResponseEntity.noContent().build();
    }
}