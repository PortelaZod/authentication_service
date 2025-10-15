package com.mrzod_services.authentication.repository;

import com.mrzod_services.authentication.entity.ForgotPasswordToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ForgotPasswordTokenRepository extends JpaRepository<ForgotPasswordToken, Long> {
    Optional<ForgotPasswordToken> findByForgotPasswordToken(String forgotPasswordToken);
}
