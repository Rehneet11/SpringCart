package com.example.ecommerce.exception;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
public class ErrorResponse {
    private int status;
    private String message;
    private LocalDateTime time;
    public ErrorResponse(int status, String message, LocalDateTime time){
        this.status=status;
        this.message=message;
        this.time=time;
    }
}
