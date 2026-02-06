package com.fall.journalApp.exception;

public class UserNameAlreadyExistException extends RuntimeException {
    public  UserNameAlreadyExistException(String message) {
        super(message);
    }
}
