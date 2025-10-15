package com.mrzod_services.authentication.dto;

import org.springframework.http.HttpStatus;

public record ExceptionDto(String message, HttpStatus httpStatus, int httpStatusCode) {
}
