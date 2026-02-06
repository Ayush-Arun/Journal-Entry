package com.fall.journalApp.exception;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ErrorResponse {
    private String error;
    private LocalDateTime timestamp;
    private int status;

    public ErrorResponse(String error, LocalDateTime timestamp, int status) {
        this.error = error;
        this.timestamp = timestamp;
        this.status = status;
    }

}
