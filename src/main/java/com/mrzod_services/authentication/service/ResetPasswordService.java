package com.mrzod_services.authentication.service;

import com.mrzod_services.authentication.dto.ForgotPasswordDto;
import com.mrzod_services.authentication.dto.ResetPasswordDto;
import org.springframework.web.bind.annotation.RequestBody;

public interface ResetPasswordService {
    void updatePassword(ResetPasswordDto resetPasswordDto);
}
