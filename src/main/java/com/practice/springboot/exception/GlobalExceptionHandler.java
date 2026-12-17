package com.practice.springboot.exception;

/*
    날짜: 2026-12-17 목요일
    주제: 전역 예외 처리

    [개념]
    - RestControllerAdvice: Controller에서 전파된 예외를 공통으로 처리
    - ExceptionHandler: 처리할 예외의 종류 지정
    - ResponseEntity: HTTP 상태 코드와 응답 데이터 반환
 */

import com.practice.springboot.dto.ErrorResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {

    // IllegalArgumentException 발생 시 처리
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDTO> handleIllegalArgumentException(IllegalArgumentException e) {

        // 오류 응답 객체 생성
        ErrorResponseDTO error = new ErrorResponseDTO(400, e.getMessage());

        // HTTP 400 상태 코드와 오류 객체 반환
        return ResponseEntity.badRequest().body(error);
    }
}