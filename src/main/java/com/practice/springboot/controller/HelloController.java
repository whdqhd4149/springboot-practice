package com.practice.springboot.controller;

/*
     날짜: 2026-12-15 화요일
     주제: 첫 번째 REST API

     [개념]
     - Controller: 클라이언트의 요청을 처리하는 클래스
     - RestController: 메서드의 반환값을 HTTP 응답 본문으로 전달
     - GetMapping: 특정 경로의 HTTP GET 요청을 메서드와 연결
 */

import com.practice.springboot.dto.AccountDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
public class HelloController {

    // /hello 주소로 GET 요청이 들어오면 실행
    @GetMapping("/hello")
    public String hello(){
        // 클라이언트에게 문자열 반환
        return "Hello Spring Boot!";
    }

    // 종목명 반환
    @GetMapping("/stock")
    public String stock(){
        return "삼성전자";
    }

    // 계좌 잔액 반환
    @GetMapping("/balance")
    public int balance(){
        return 5000000;
    }

    @GetMapping("/account")
    public AccountDTO account(){

        AccountDTO account = new AccountDTO(1001, 5000000, "주식계좌");

        return account;
    }

    /*
        [개념]
        - List: 여러 데이터를 순서대로 관리하는 인터페이스
        - ArrayList: List를 구현한 클래스
        - JSON Array: 여러 데이터를 배열 형태로 표현한 형식
     */

    @GetMapping("/accounts")
    public List<AccountDTO> accounts(){

        // 계좌 객체를 저장할 리스트 생성
        List<AccountDTO> accounts = new ArrayList<>();

        // 계좌 객체 생성 및 리스트에 추가
        accounts.add(new AccountDTO(1001, 5000000, "주식계좌"));
        accounts.add(new AccountDTO(1002, 3000000, "입출금계좌"));
        accounts.add(new AccountDTO(1003, 7000000, "저축계좌"));

        return accounts;
    }
}
