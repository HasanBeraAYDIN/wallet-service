package com.hasanbera.wallet_service.controller;

import com.hasanbera.wallet_service.dto.CreateWalletRequest;
import com.hasanbera.wallet_service.dto.DepositRequest;
import com.hasanbera.wallet_service.dto.WalletResponse;
import com.hasanbera.wallet_service.dto.WithdrawRequest;
import com.hasanbera.wallet_service.service.WalletService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping
    public ResponseEntity<WalletResponse> create(@Valid @RequestBody CreateWalletRequest request) {
        WalletResponse response = walletService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WalletResponse> getById(@PathVariable Long id) {
        WalletResponse response = walletService.getById(id);
        return ResponseEntity.ok(response);
    }
    @PostMapping("/{id}/deposits")
    public ResponseEntity<WalletResponse> deposit(@PathVariable Long id,@Valid @RequestBody DepositRequest request){
        WalletResponse response = walletService.deposit(id,request.amount());
        return ResponseEntity.ok(response);
    }
    @PostMapping("/{id}/withdrawals")
    public ResponseEntity<WalletResponse> withdraw(@PathVariable Long id, @Valid @RequestBody WithdrawRequest request){
        WalletResponse response = walletService.withdraw(id,request.amount());
        return ResponseEntity.ok(response);
    }
}
