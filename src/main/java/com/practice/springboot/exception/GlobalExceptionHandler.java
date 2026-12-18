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
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.validation.FieldError;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // IllegalArgumentException 발생 시 처리
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDTO> handleIllegalArgumentException(IllegalArgumentException e){

        ErrorResponseDTO error = new ErrorResponseDTO(400, e.getMessage());

        return ResponseEntity.badRequest().body(error);
    }

    // DTO 유효성 검증 실패 시 처리
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidationException(MethodArgumentNotValidException e) {

        // 유효성 검증에 실패한 필드의 오류 정보 가져오기
        FieldError fieldError = e.getBindingResult().getFieldError();

        // 기본 오류 메시지 설정
        String message = "입력값이 올바르지 않습니다.";

        // 필드 오류가 존재하면 설정된 오류 메시지 가져오기
        if(fieldError != null){
            message = fieldError.getDefaultMessage();
        }

        // 오류 응답 객체 생성
        ErrorResponseDTO error = new ErrorResponseDTO(400, message);

        // HTTP 400 상태 코드와 오류 객체 반환
        return ResponseEntity.badRequest().body(error);
    }
}