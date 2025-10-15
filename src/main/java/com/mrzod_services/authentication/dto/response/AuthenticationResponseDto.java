package com.mrzod_services.authentication.dto.response;

import org.springframework.http.HttpStatus;

public record AuthenticationResponseDto(HttpStatus httpStatus, int statusCode, String authenticationToken) {
}
