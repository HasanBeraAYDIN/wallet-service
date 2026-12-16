package com.hasanbera.wallet_service.controller;

import com.hasanbera.wallet_service.dto.TransferRequest;
import com.hasanbera.wallet_service.dto.TransferResponse;
import com.hasanbera.wallet_service.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transfers")
public class TransferController {

    private final WalletService walletService;

    public TransferController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping
    public ResponseEntity<TransferResponse> transfer(@Valid @RequestBody TransferRequest request) {
        TransferResponse response = walletService.transfer(
                request.fromWalletId(), request.toWalletId(), request.amount());
        return ResponseEntity.ok(response);
    }
}