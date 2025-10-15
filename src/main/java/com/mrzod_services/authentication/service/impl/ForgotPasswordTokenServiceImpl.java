package com.mrzod_services.authentication.service.impl;

import com.mrzod_services.authentication.dto.ForgotPasswordDto;
import com.mrzod_services.authentication.dto.response.ForgotPasswordTokenResponseDto;
import com.mrzod_services.authentication.entity.ForgotPasswordToken;
import com.mrzod_services.authentication.entity.User;
import com.mrzod_services.authentication.repository.ForgotPasswordTokenRepository;
import com.mrzod_services.authentication.repository.UserRepository;
import com.mrzod_services.authentication.service.ForgotPasswordTokenService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ForgotPasswordTokenServiceImpl implements ForgotPasswordTokenService {

    private ForgotPasswordTokenRepository forgotPasswordTokenRepository;

    private UserRepository userRepository;

    public ForgotPasswordTokenServiceImpl(ForgotPasswordTokenRepository forgotPasswordTokenRepository, UserRepository userRepository) {
        this.forgotPasswordTokenRepository = forgotPasswordTokenRepository;
        this.userRepository = userRepository;
    }

    @Override
    public ForgotPasswordTokenResponseDto issueForgotPasswordToken(ForgotPasswordDto dto) {

        Optional<User> user = userRepository.findUserByEmail(dto.email());

        if (user.isEmpty()) {
            throw new UsernameNotFoundException("User not found");
        }

        ForgotPasswordToken newToken = new ForgotPasswordToken(user.get());

        forgotPasswordTokenRepository.save(newToken);

        var response = new ForgotPasswordTokenResponseDto(newToken.getForgotPasswordToken(), user.get().getId());
        return response;
    }
}
