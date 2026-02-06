package com.fall.journalApp.exception;

public class UserEntryNotFoundException extends RuntimeException {
    public UserEntryNotFoundException(String message) {
        super(message);
    }
}
