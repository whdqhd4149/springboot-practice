package com.practice.springboot.controller;

/*
    날짜: 2026-12-15
    주제: 공통 요청 경로 설정

    [개념]
    - RequestMapping: 공통 요청 경로 설정
    - GetMapping: GET 요청 경로와 메서드 연결

    [주의사항]
    - 클래스와 메서드에 설정한 경로는 결합된다.
    - 동일한 HTTP Method와 요청 경로가 중복되지 않도록 한다.
 */

import com.practice.springboot.service.AccountService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import com.practice.springboot.dto.AccountDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    // 생성자 주입
    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    @GetMapping("/balance")
    public int getBalance(){
        return 5000000;
    }

    @GetMapping("/number")
    public int getAccountNumber(){
        return 1001;
    }

    /*
        [개념]
        - RequestParam: 쿼리 파라미터를 메서드의 매개변수로 전달
        - 전달받은 문자열을 지정된 자료형으로 자동 변환
     */

    @GetMapping("/search")
    public String searchAccount(
            @RequestParam("accountNumber") int accountNumber) {

        return "조회 계좌번호: " + accountNumber;
    }

    /*
        주제: 여러 개의 요청 파라미터 전달

        [개념]
        - 여러 개의 @RequestParam 사용
        - & : 쿼리 파라미터 구분
        - 요청 데이터의 자동 자료형 변환

        [주의사항]
        - 파라미터 이름이 일치해야 한다.
        - 지정된 자료형에 맞는 값을 전달해야 한다.
     */

    @GetMapping("/order")
    public String order(
            @RequestParam("accountNumber") int accountNumber,
            @RequestParam("stockName") String stockName,
            @RequestParam("quantity") int quantity){

        return "계좌번호: " + accountNumber
                + ", 종목명: " + stockName
                + ", 주문 수량: " + quantity;
    }

    /*
        [개념]
        - required: 파라미터 필수 여부 설정

        [주의사항]
        - required = false일 경우 값이 없으면 null이 전달될 수 있다.
     */

    @GetMapping("/filter")
    public String filter(
            @RequestParam("accountNumber") int accountNumber,
            @RequestParam(value = "stockName", required = false) String stockName){

        return "계좌번호: " + accountNumber
                + ", 종목명: " + stockName;
    }

    /*
        [개념]
        - defaultValue: 파라미터의 기본값 설정
        - 페이징(pagination): 데이터를 일정 개수씩 나누어 조회

        [주의사항]
        - defaultValue를 설정하면 파라미터를 생략할 수 있다.
     */

    @GetMapping("/history")
    public String history(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "size", defaultValue = "10") int size){

        return "페이지: " + page
                + ", 조회 개수: " + size;
    }

    /*
        주제: URL 경로를 통한 데이터 전달

        [개념]
        - PathVariable: URL 경로에 포함된 값을 매개변수로 전달
        - {accountNumber}: 값을 전달받을 경로 변수

        [주의사항]
        - 경로 변수 이름과 PathVariable의 이름이 일치해야 한다.
        - 지정된 자료형에 맞는 값을 전달해야 한다.
     */

    @GetMapping("/{accountNumber}")
    public String getAccount(@PathVariable int accountNumber) {
        return accountService.getAccount(accountNumber);
    }

    /*
        주제: 경로 변수와 쿼리 파라미터 함께 사용

        [개념]
        - PathVariable: 조회 대상 식별
        - RequestParam: 조회 조건 설정

        [주의사항]
        - 경로 변수와 쿼리 파라미터를 구분한다.
        - 필수값과 선택값을 구분한다.
     */

    @GetMapping("/{accountNumber}/transactions")
    public String getTransactions(
            @PathVariable("accountNumber") int accountNumber,
            @RequestParam(value = "stockName", required = false) String stockName,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "size", defaultValue = "10") int size){

        return "계좌번호: " + accountNumber
                + ", 종목명: " + stockName
                + ", 페이지: " + page
                + ", 조회 개수: " + size;
    }

    /*
        주제: POST 요청 및 JSON 데이터 전달

        [개념]
        - PostMapping: HTTP POST 요청 처리
        - RequestBody: 요청 본문의 데이터를 객체로 변환
        - 역직렬화: JSON 데이터를 Java 객체로 변환

        [주의사항]
        - 요청 JSON의 필드명과 DTO의 필드명을 일치시킨다.
        - 요청 데이터의 자료형을 확인한다.
     */

    @PostMapping("/register")
    public ResponseEntity<?> registerAccount(@RequestBody AccountDTO account){

//        // 전달받은 데이터 콘솔 출력
//        System.out.println("계좌번호: " + account.getAccountNumber());
//        System.out.println("잔액: " + account.getBalance());
//        System.out.println("계좌 유형: " + account.getAccountType());
//
//        // 전달받은 객체 반환
//        return account;

        // 계좌번호 유효성 검사
        if(account.getAccountNumber() <= 0){
            return ResponseEntity.badRequest().body("잘못된 계좌번호입니다.");
        }

        // 잔액 유효성 검사
        if(account.getBalance() < 0){
            return ResponseEntity.badRequest().body("잔액은 음수일 수 없습니다.");
        }

        // 정상 응답
        return ResponseEntity.ok(account);
    }

    @PostMapping("/deposit")
    public ResponseEntity<String> deposit(@RequestParam int amount){

        try {
            // Service의 입금 메서드 호출
            String result = accountService.deposit(amount);

            // 정상 처리 : 200
            return ResponseEntity.ok(result);

        } catch (IllegalArgumentException e){

            // 잘못된 요청: 400
            return ResponseEntity.badRequest().body(e.getMessage());

        }
    }




}
