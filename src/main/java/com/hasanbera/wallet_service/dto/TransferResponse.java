package com.hasanbera.wallet_service.dto;

import java.math.BigDecimal;

public record TransferResponse(
        Long fromWalletId,
        BigDecimal fromBalance,
        Long toWalletId,
        BigDecimal toBalance,
        BigDecimal amount
) {}