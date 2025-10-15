package com.mrzod_services.authentication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.beans.factory.annotation.Value;

public record ResetPasswordDto(
        @NotBlank(message = "Campo obrigatório.")
        @Size(min = 6)
        String forgotPasswordToken,

        @NotBlank(message = "Campo obrigatório.")
        String ownerId,

        @NotBlank(message = "Campo obrigatório.")
        @Size(min = 6, max = 16, message = "Min 6 caracteres, Max 16.")
        String newPassword
) {
}
