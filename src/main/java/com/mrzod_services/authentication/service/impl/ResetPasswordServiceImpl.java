package com.mrzod_services.authentication.service.impl;

import com.mrzod_services.authentication.dto.ResetPasswordDto;
import com.mrzod_services.authentication.exception.InvalidForgotPasswordTokenException;
import com.mrzod_services.authentication.repository.ForgotPasswordTokenRepository;
import com.mrzod_services.authentication.repository.UserRepository;
import com.mrzod_services.authentication.service.ForgotPasswordTokenService;
import com.mrzod_services.authentication.service.ResetPasswordService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ResetPasswordServiceImpl implements ResetPasswordService {

    private final UserRepository userRepository;

    private final ForgotPasswordTokenRepository forgotPasswordTokenRepository;

    public ResetPasswordServiceImpl(UserRepository userRepository, ForgotPasswordTokenRepository forgotPasswordTokenRepository) {
        this.userRepository = userRepository;
        this.forgotPasswordTokenRepository = forgotPasswordTokenRepository;
    }

    @Override
    public void updatePassword(ResetPasswordDto resetPasswordDto) {
        var optUser = userRepository.findById(resetPasswordDto.ownerId());
        var forgotPasswordToken = forgotPasswordTokenRepository.findByForgotPasswordToken(resetPasswordDto.forgotPasswordToken());

        if (optUser.isEmpty()) {
            throw new UsernameNotFoundException("User not found");
        }

        if (forgotPasswordToken.isEmpty()) {
            throw new InvalidForgotPasswordTokenException("Invalid token");
        }

        optUser.get().setPassword(new BCryptPasswordEncoder().encode(resetPasswordDto.newPassword()));

        userRepository.save(optUser.get());

    }
}
