package com.hasanbera.wallet_service.dto;

import jakarta.validation.constraints.NotNull;

public record CreateWalletRequest(@NotNull Long userId) {
}
