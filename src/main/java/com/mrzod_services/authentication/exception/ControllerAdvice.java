
package com.mrzod_services.authentication.exception;

import com.mrzod_services.authentication.dto.ExceptionDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerAdvice {

    @ExceptionHandler
    public ResponseEntity<ExceptionDto> handleUserEmailAlreadyInUseException(UserEmailAlreadyInUseException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ExceptionDto(exception.getMessage(), HttpStatus.CONFLICT, HttpStatus.CONFLICT.value()));
    }

    @ExceptionHandler
    public ResponseEntity<ExceptionDto> handleIllegalArgumentException(BadCredentialsException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ExceptionDto(exception.getMessage(), HttpStatus.BAD_REQUEST, HttpStatus.BAD_REQUEST.value()));
    }

    @ExceptionHandler
    public ResponseEntity<ExceptionDto> handleUsernameNotFoundException(UsernameNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ExceptionDto(exception.getMessage(), HttpStatus.BAD_REQUEST, HttpStatus.BAD_REQUEST.value()));
    }

    @ExceptionHandler
    public ResponseEntity<ExceptionDto> handleInvalidForgotPasswordToken(InvalidForgotPasswordTokenException exception){
        ExceptionDto response = new ExceptionDto(exception.getMessage(), HttpStatus.BAD_REQUEST, HttpStatus.BAD_REQUEST.value());
        return ResponseEntity.badRequest().body(response);
    }

}
