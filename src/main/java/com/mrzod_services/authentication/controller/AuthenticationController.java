package com.mrzod_services.authentication.controller;

import com.mrzod_services.authentication.dto.AuthenticationDto;
import com.mrzod_services.authentication.dto.ForgotPasswordDto;
import com.mrzod_services.authentication.dto.ResetPasswordDto;
import com.mrzod_services.authentication.dto.response.AuthenticationResponseDto;
import com.mrzod_services.authentication.dto.response.ForgotPasswordTokenResponseDto;
import com.mrzod_services.authentication.entity.User;
import com.mrzod_services.authentication.service.AuthenticationService;
import com.mrzod_services.authentication.service.ForgotPasswordTokenService;
import com.mrzod_services.authentication.service.ResetPasswordService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    private final ForgotPasswordTokenService forgotPasswordTokenService;

    private final ResetPasswordService resetPasswordService;

    public AuthenticationController(AuthenticationService authenticationService, ForgotPasswordTokenService forgotPasswordTokenService, ResetPasswordService resetPasswordService) {
        this.authenticationService = authenticationService;
        this.forgotPasswordTokenService = forgotPasswordTokenService;
        this.resetPasswordService = resetPasswordService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody @Valid AuthenticationDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authenticationService.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponseDto> login(@RequestBody @Valid AuthenticationDto dto) {
        String authenticationToken = authenticationService.login(dto);
        AuthenticationResponseDto response = new AuthenticationResponseDto(HttpStatus.OK, HttpStatus.OK.value(), authenticationToken);
        return ResponseEntity.ok().body(response);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<ForgotPasswordTokenResponseDto> forgotPassword(@RequestBody @Valid ForgotPasswordDto dto) {
        var response = forgotPasswordTokenService.issueForgotPasswordToken(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/reset-password")
    public ResponseEntity resetPassword(@RequestBody @Valid ResetPasswordDto dto) {
        resetPasswordService.updatePassword(dto);
        return ResponseEntity.ok().build();
    }

}
