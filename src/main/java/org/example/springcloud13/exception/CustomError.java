package org.example.springcloud13.exception;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CustomError {
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
    private int httpCode;
    private String message;
}

