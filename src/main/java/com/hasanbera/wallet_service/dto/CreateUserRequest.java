package com.hasanbera.wallet_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @NotBlank(message = "name boş olamaz")
        @Size(max = 100, message = "name en fazla 100 karakter olabilir")
        String name,

        @NotBlank(message = "email boş olamaz")
        @Email(message = "email geçerli formatta olmalı")
        String email
) {
}
