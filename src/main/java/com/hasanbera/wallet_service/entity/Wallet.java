package com.hasanbera.wallet_service.entity;

import com.hasanbera.wallet_service.exception.InsufficientBalanceException;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "wallets")
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Wallet() {
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (balance == null) {
            balance = BigDecimal.ZERO;
        }
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void deposit(BigDecimal amount){
        if (amount == null || amount.signum() <= 0 ) throw new IllegalArgumentException("Tutar Pozitif olmalı");
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount){
        if (amount == null || amount.signum() <= 0 ) throw new IllegalArgumentException("Tutar Pozitif olmalı");
        if (balance.compareTo(amount) < 0 ) throw new InsufficientBalanceException("Yetersiz Bakiye");

        balance = balance.subtract(amount);

    }
}
