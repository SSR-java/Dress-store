package org.example.dressstore.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.example.dressstore.controller.dto.ErrorResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalException {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponseDto> handleBusinessException(BusinessException e, HttpServletRequest request) {

        ErrorResponseDto response = new ErrorResponseDto();
        response.setCause(e.getMessage());
        response.setError_code(e.getErrorCode().getCode());
        response.setTime(LocalDateTime.now());
        response.setPath(request.getServletPath());
        return new ResponseEntity<>(response, e.getStatus());
    }

}
