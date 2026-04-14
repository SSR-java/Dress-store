package org.example.dressstore.controller.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ErrorResponseDto {
    private String cause;
    private String error_code;
    private LocalDateTime time;
    private String path;
}
