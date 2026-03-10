package com.SpringIntroduction.module1introduction.exceptions;

public class resourceNotFoundException extends RuntimeException {
    public resourceNotFoundException(String message) {
        super(message);
    }
}
