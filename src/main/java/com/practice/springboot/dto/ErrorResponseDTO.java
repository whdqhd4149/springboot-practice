package com.practice.springboot.dto;

/*
    날짜: 2026-12-17 목요일
    주제: 오류 응답 DTO

    [개념]
    - 오류 정보를 클라이언트에 전달하는 객체
    - status: HTTP 상태 코드
    - message: 오류 메시지

    [주의사항]
    - 불필요한 내부 시스템 정보를 포함하지 않는다.
    - 오류 응답 형식을 일관되게 유지한다.
 */

public class ErrorResponseDTO {

    private int status;
    private String message;

    // 생성자
    public ErrorResponseDTO(int status, String message){
        this.status = status;
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
