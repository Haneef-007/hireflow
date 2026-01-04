package com.example.hireflow.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private LocalDateTime timestamp;
    private int code;
    private String message;
    private T body;

    public static <T> ApiResponse<T> of(int code, String message) {
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .code(code)
                .message(message)
                .build();
    }

    public static <T> ApiResponse<T> of(int code, String message, T body) {
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .code(code)
                .message(message)
                .body(body)
                .build();
    }
}
