package com.mrzod_services.authentication.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthenticationDto(
        @NotBlank(message = "Campo Email não pode ser vazio.")
        @Email(message = "Informe um Email válido.")
        String email,

        @NotBlank(message = "Campo senha não pode ser vazio.")
        c
        String password) {}
