package com.mrzod_services.authentication.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ForgotPasswordDto(
        @NotBlank(message = "Campo Email não pode ser vazio.")
        @Email(message = "Informe um Email válido.")
        String email) {
}
