package com.hasanbera.wallet_service.service;

import com.hasanbera.wallet_service.dto.CreateWalletRequest;
import com.hasanbera.wallet_service.dto.TransferResponse;
import com.hasanbera.wallet_service.dto.WalletResponse;
import com.hasanbera.wallet_service.entity.User;
import com.hasanbera.wallet_service.entity.Wallet;
import com.hasanbera.wallet_service.exception.ResourceNotFoundException;
import com.hasanbera.wallet_service.repository.UserRepository;
import com.hasanbera.wallet_service.repository.WalletRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class WalletService {

    private final WalletRepository walletRepository;
    private final UserRepository userRepository;

    public WalletService(WalletRepository walletRepository, UserRepository userRepository) {
        this.walletRepository = walletRepository;
        this.userRepository = userRepository;
    }

    public WalletResponse create(CreateWalletRequest request) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("Kullanıcı bulunamadı"));

        Wallet wallet = new Wallet();
        wallet.setUser(user);

        Wallet saved = walletRepository.save(wallet);
        return WalletResponse.from(saved);
    }

    public WalletResponse getById(Long id) {
        Wallet wallet = walletRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cüzdan bulunamadı"));

        return WalletResponse.from(wallet);
    }
    @Transactional
    public WalletResponse deposit(Long id, BigDecimal amount){
        Wallet wallet = walletRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cüzdan bulunamadı"));
        wallet.deposit(amount);
        return WalletResponse.from(wallet);
    }
    @Transactional
    public WalletResponse withdraw(Long id, BigDecimal amount){
        Wallet wallet = walletRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cüzdan bulunamadı"));
        wallet.withdraw(amount);
        return WalletResponse.from(wallet);
    }
    @Transactional
    public TransferResponse transfer(Long fromId, Long toId, BigDecimal amount) {
        if (fromId.equals(toId)) {
            throw new IllegalArgumentException("Aynı cüzdana transfer yapılamaz");
        }

        Wallet from = walletRepository.findById(fromId)
                .orElseThrow(() -> new ResourceNotFoundException("Gönderen cüzdan bulunamadı"));
        Wallet to = walletRepository.findById(toId)
                .orElseThrow(() -> new ResourceNotFoundException("Alıcı cüzdan bulunamadı"));

        from.withdraw(amount);
        to.deposit(amount);

        return new TransferResponse(
                from.getId(), from.getBalance(),
                to.getId(), to.getBalance(),
                amount);
    }

}
