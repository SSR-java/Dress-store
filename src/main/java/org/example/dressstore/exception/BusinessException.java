package org.example.dressstore.exception;


import lombok.Getter;
import org.example.dressstore.constants.ErrorCode;
import org.springframework.http.HttpStatus;

@Getter
public class BusinessException extends RuntimeException {
    private final String message;
    private final ErrorCode errorCode;
    private final HttpStatus status;

    public BusinessException(String message, ErrorCode code, HttpStatus status){
        this.message = message;
        this.errorCode = code;
        this.status = status;
    }
}
