package com.mrzod_services.authentication.exception;

public class InvalidForgotPasswordTokenException extends RuntimeException {
    public InvalidForgotPasswordTokenException(String message) {
        super(message);
    }
}
