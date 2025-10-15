package com.mrzod_services.authentication.service;

import com.mrzod_services.authentication.dto.ForgotPasswordDto;
import com.mrzod_services.authentication.dto.response.ForgotPasswordTokenResponseDto;

public interface ForgotPasswordTokenService {
    ForgotPasswordTokenResponseDto issueForgotPasswordToken(ForgotPasswordDto dto);
}
